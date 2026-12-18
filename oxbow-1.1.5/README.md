# Oxbow

A shop template: the shop front, a category grid, search, one product with its options, the
cart, a three-step checkout, the order confirmation, and the order history. Every page comes
with its unhappy states: an option sold out, a cart that changed, a rejected discount code, an
address that cannot be used, and a payment that did not go through.

## What is in this folder

    pages/          every page, oxbow.css and the pictures
    frameworks/     the sample data, and an example controller for each framework
    CHANGELOG.md    what changed in each version
    DESIGN.md       why each page looks the way it does, for when you restyle it

## Look at it

In the plain HTML edition, open `pages/index.html` in a browser and click around. The pages link
to each other.

The Thymeleaf, FreeMarker and JTE editions need an application to render them. Your framework's
guide, in `frameworks/`, has every page running in yours with sample data in a few minutes. To
click through in a browser first, download the plain HTML edition as well: it is the same pages,
and one purchase covers every edition.

## Run it in your app

Open `frameworks/`, pick the folder for your framework, and follow the README in it. It takes
about five minutes, and at the end every page runs in your app with sample data.

## Use your own data

Every page reads one object, `OxbowModel`, which is in `frameworks/`. Its class comment lists
every field and the pages that show it. Replace the sample values with yours.

`frameworks/PAGES.md` lists, page by page, the fields each page reads and where it links. Step 4
of your framework's guide serves your first page from your own data, and every other page is
the same few lines.

Three rules keep all three engines working:

- Pass text as a `String`, including prices, quantities and dates. FreeMarker formats a raw
  number for the reader's locale, and the other engines do not.
- Never pass `null`. Pass `""` or an empty list instead. FreeMarker stops on a null.
- Give FreeMarker maps, not records. `asMap()` on the model shows the shape it expects.

## Change the look

Every colour is a custom property at the top of `oxbow.css`. Change them there, and the whole
set follows. The buttons are one of them, `--coffee`. The pages use no JavaScript and no inline
styles. The pictures in `pages/images/` are drawn placeholders you may keep or replace.

## Updating

Your version is the top entry in `CHANGELOG.md`, and it is in the name of this folder. Each
entry says what changed and what, if anything, you need to do.

A patch or a minor version never renames or removes a page or a field. A major version can,
and its entry says how to upgrade.

To update, unzip the new version beside this one, so nothing is overwritten, and compare:

    diff -r oxbow-1.0.0 oxbow-1.1.0
