#!/usr/bin/env python3
"""Generate the original Luma brand assets.

Design: a minimal abstract sound wave in translucent glass, over graphite.
Silver to muted-cyan gradient, fine glass border, one soft specular highlight.
No text, no copied artwork.
"""
import math, os
from PIL import Image, ImageDraw, ImageFilter, ImageFont

SS = 4  # supersample factor
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))

GRAPHITE_TOP = (25, 28, 33)
GRAPHITE_BOT = (10, 11, 13)
SILVER = (242, 246, 248)
CYAN = (150, 196, 212)
GLOW = (110, 158, 178)


def vgrad(size, top, bot):
    w, h = size
    g = Image.new("RGB", (1, h))
    for y in range(h):
        t = y / max(1, h - 1)
        g.putpixel((0, y), tuple(round(top[i] + (bot[i] - top[i]) * t) for i in range(3)))
    return g.resize((w, h), Image.BILINEAR)


def radial(size, centre, radius, colour, peak=255):
    """Soft radial falloff on an L mask."""
    w, h = size
    m = Image.new("L", (w, h), 0)
    d = ImageDraw.Draw(m)
    steps = 48
    for i in range(steps, 0, -1):
        r = radius * i / steps
        a = int(peak * (1 - i / steps) ** 1.6)
        d.ellipse([centre[0] - r, centre[1] - r, centre[0] + r, centre[1] + r], fill=a)
    return m.filter(ImageFilter.GaussianBlur(radius / 12))


def wave_points(size, inset=0.26, amp=0.15, cycles=1.6, samples=240):
    """A sine sound wave across the middle of the canvas."""
    w = size
    x0, x1 = w * inset, w * (1 - inset)
    mid = w * 0.5
    pts = []
    for i in range(samples + 1):
        t = i / samples
        x = x0 + (x1 - x0) * t
        # One full swell and back: reads as a wave, not as a sine plot.
        y = mid - math.sin(t * math.pi * 2 * cycles) * w * amp * math.sin(t * math.pi)
        pts.append((x, y))
    return pts


def draw_wave(size, width_frac=0.088, inset=0.26, amp=0.15, glow=True):
    """RGBA layer holding the wave, silver to cyan left-to-right."""
    w = size
    mask = Image.new("L", (w, w), 0)
    d = ImageDraw.Draw(mask)
    pts = wave_points(w, inset=inset, amp=amp)
    lw = max(2, int(w * width_frac))
    # Stamped rather than stroked: PIL's wide polyline leaves seams on the
    # steep parts of the curve, which read as dashes across the stroke.
    step = max(1, lw // 12)
    total = len(pts) - 1
    for i in range(total):
        (ax, ay), (bx, by) = pts[i], pts[i + 1]
        dist = math.hypot(bx - ax, by - ay)
        n = max(1, int(dist / step))
        for k in range(n + 1):
            t = k / n
            # Tapered ends: a capsule with hard round caps reads as beads on a
            # string, so the stroke thins to a point at either end instead.
            along = (i + t) / total
            taper = min(1.0, math.sin(min(1.0, along / 0.10) * math.pi / 2),
                        math.sin(min(1.0, (1 - along) / 0.10) * math.pi / 2))
            r = lw / 2 * (0.22 + 0.78 * taper)
            cx, cy = ax + (bx - ax) * t, ay + (by - ay) * t
            d.ellipse([cx - r, cy - r, cx + r, cy + r], fill=255)
    mask = mask.filter(ImageFilter.GaussianBlur(max(1, w * 0.0015)))

    grad = Image.new("RGB", (w, 1))
    for x in range(w):
        t = x / max(1, w - 1)
        grad.putpixel((x, 0), tuple(round(SILVER[i] + (CYAN[i] - SILVER[i]) * t) for i in range(3)))
    grad = grad.resize((w, w), Image.BILINEAR)

    layer = Image.new("RGBA", (w, w), (0, 0, 0, 0))
    layer.paste(grad, (0, 0), mask)
    if glow:
        halo = Image.new("RGBA", (w, w), (0, 0, 0, 0))
        halo.paste(Image.new("RGB", (w, w), GLOW), (0, 0), mask)
        halo = halo.filter(ImageFilter.GaussianBlur(w * 0.028))
        halo.putalpha(halo.getchannel("A").point(lambda a: int(a * 0.30)))
        layer = Image.alpha_composite(halo, layer)
    return layer


def plate(size, radius_frac=0.265, inset_frac=0.055, circle=False):
    """The glass plate: translucent fill, fine border, one specular sweep."""
    w = size
    pad = int(w * inset_frac)
    r = int(w * radius_frac)
    box = [pad, pad, w - pad, w - pad]

    def shape(d, fill=None, outline=None, width=0):
        if circle:
            d.ellipse(box, fill=fill, outline=outline, width=width)
        else:
            d.rounded_rectangle(box, radius=r, fill=fill, outline=outline, width=width)

    fill = Image.new("RGBA", (w, w), (0, 0, 0, 0))
    fm = Image.new("L", (w, w), 0)
    shape(ImageDraw.Draw(fm), fill=255)
    shade = vgrad((w, w), (46, 50, 57), (16, 18, 21)).convert("RGBA")
    fill.paste(shade, (0, 0), fm)
    fill.putalpha(fm.point(lambda a: int(a * 0.55)))

    edge = Image.new("RGBA", (w, w), (0, 0, 0, 0))
    em = Image.new("L", (w, w), 0)
    shape(ImageDraw.Draw(em), outline=255, width=max(2, int(w * 0.0055)))
    edge.paste(Image.new("RGB", (w, w), (226, 236, 242)), (0, 0), em)
    edge.putalpha(em.point(lambda a: int(a * 0.72)))

    spec = radial((w, w), (w * 0.30, w * 0.20), w * 0.42, (255, 255, 255), peak=64)
    spec = Image.composite(Image.new("RGBA", (w, w), (255, 255, 255, 255)),
                           Image.new("RGBA", (w, w), (0, 0, 0, 0)), spec)

    out = Image.new("RGBA", (w, w), (0, 0, 0, 0))
    out = Image.alpha_composite(out, fill)
    out = Image.alpha_composite(out, edge)
    out = Image.alpha_composite(out, spec)
    return out


def background(size):
    w = size
    img = vgrad((w, w), GRAPHITE_TOP, GRAPHITE_BOT).convert("RGBA")
    warm = radial((w, w), (w * 0.5, w * 0.34), w * 0.75, (255, 255, 255), peak=26)
    img = Image.alpha_composite(img, Image.merge("RGBA", (
        Image.new("L", (w, w), 255), Image.new("L", (w, w), 255),
        Image.new("L", (w, w), 255), warm)))
    vig = radial((w, w), (w * 0.5, w * 0.5), w * 0.95, (0, 0, 0), peak=90)
    img = Image.alpha_composite(img, Image.merge("RGBA", (
        Image.new("L", (w, w), 0), Image.new("L", (w, w), 0),
        Image.new("L", (w, w), 0), vig)))
    return img


def icon(size, round_mask=False):
    w = size * SS
    img = background(w)
    # A circular launcher icon gets a circular plate: a squircle inside a circle
    # would show its own edge twice.
    img = Image.alpha_composite(img, plate(w, circle=round_mask, inset_frac=0.055 if not round_mask else 0.03))
    img = Image.alpha_composite(img, draw_wave(w))
    if round_mask:
        m = Image.new("L", (w, w), 0)
        ImageDraw.Draw(m).ellipse([0, 0, w - 1, w - 1], fill=255)
        img.putalpha(m)
    return img.resize((size, size), Image.LANCZOS)


def foreground(size):
    """Adaptive-icon front layer: the mark alone, inside the 66/108 safe zone."""
    w = size * SS
    layer = Image.new("RGBA", (w, w), (0, 0, 0, 0))
    inner = int(w * 0.66)
    off = (w - inner) // 2
    layer.paste(draw_wave(inner, width_frac=0.105, inset=0.22, amp=0.17), (off, off))
    return layer.resize((size, size), Image.LANCZOS)


def save(img, path, mode=None):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    out = img.convert(mode) if mode else img
    out.save(path)
    print("wrote", path, out.size)


DENSITIES = {"mdpi": (48, 108), "hdpi": (72, 162), "xhdpi": (96, 216),
             "xxhdpi": (144, 324), "xxxhdpi": (192, 432)}

for name, (launcher, adaptive) in DENSITIES.items():
    base = f"{ROOT}/app/src/main/res/mipmap-{name}"
    save(icon(launcher), f"{base}/ic_launcher.png")
    save(icon(launcher, round_mask=True), f"{base}/ic_launcher_round.png")
    save(foreground(adaptive), f"{base}/ic_launcher_foreground.png")
    save(background(adaptive * SS // SS), f"{base}/ic_launcher_background.png", "RGB")

save(icon(500), f"{ROOT}/app/icon-src/icona.png")
save(foreground(500), f"{ROOT}/app/icon-src/wave-glow.png")
save(icon(512), f"{ROOT}/docs/luma.png")
save(icon(512), f"{ROOT}/fastlane/metadata/android/en-US/images/icon.png")

# Social preview: the icon beside the name, on graphite.
W, H = 1280, 640
preview = background(W).resize((W, H), Image.LANCZOS)
mark = icon(300)
# Rounded so the icon's own plate does not sit in a dark square.
mask = Image.new("L", (300, 300), 0)
ImageDraw.Draw(mask).rounded_rectangle([0, 0, 299, 299], radius=78, fill=255)
preview.alpha_composite(Image.composite(mark, Image.new("RGBA", (300, 300), (0, 0, 0, 0)), mask), (110, (H - 300) // 2))
d = ImageDraw.Draw(preview)
font_dir = "/usr/share/fonts/truetype/dejavu"
try:
    big = ImageFont.truetype(f"{font_dir}/DejaVuSans-Bold.ttf", 96)
    small = ImageFont.truetype(f"{font_dir}/DejaVuSans.ttf", 40)
except OSError:
    big = small = ImageFont.load_default()
d.text((470, H // 2 - 96), "Luma Music", font=big, fill=(238, 244, 247))
d.text((474, H // 2 + 18), "Music, beautifully fluid.", font=small, fill=(150, 196, 212))
save(preview, f"{ROOT}/docs/social-preview.png", "RGB")
