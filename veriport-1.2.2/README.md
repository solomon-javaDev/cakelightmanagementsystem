# Veriport Admin

An admin template: signing in, a dashboard, a supplier list, one supplier in full,
the form that adds and edits one, documents, audits, the team, settings, and the error pages.
Every page comes with its empty, error and success states.

## What is in this folder

    pages/          every page, and veriport.css
    frameworks/     the sample data, and an example controller for each framework
    CHANGELOG.md    what changed in each version
    DESIGN.md       why each page looks the way it does, for when you restyle it

## Look at it

In the plain HTML edition, open `pages/overview.html` in a browser and click around. The pages
link to each other.

The Thymeleaf, FreeMarker and JTE editions need an application to render them. Your framework's
guide, in `frameworks/`, has every page running in yours with sample data in a few minutes. To
click through in a browser first, download the plain HTML edition as well: it is the same pages,
and one purchase covers every edition.

## Run it in your app

Open `frameworks/`, pick the folder for your framework, and follow the README in it. It takes
about five minutes, and at the end every page runs in your app with sample data.

## Use your own data

Every page reads one object, `VeriportModel`, which is in `frameworks/`. Its class comment lists
every field and the pages that show it. Replace the sample values with yours.

`frameworks/PAGES.md` lists, page by page, the fields each page reads and where it links. Step 4
of your framework's guide serves your first page from your own data, and every other page is
the same few lines.

Three rules keep all three engines working:

- Pass text as a `String`, including numbers and dates. FreeMarker formats a raw number for the
  reader's locale, and the other engines do not.
- Never pass `null`. Pass `""` or an empty list instead. FreeMarker stops on a null.
- Give FreeMarker maps, not records. `asMap()` on the model shows the shape it expects.

## Change the look

Every colour is a custom property at the top of `veriport.css`. Change them there, and the
whole set follows. The pages use no JavaScript and no inline styles: the risk meter's width comes from
`data-width` and a rule in the stylesheet.

## Updating

Your version is the top entry in `CHANGELOG.md`, and it is in the name of this folder. Each
entry says what changed and what, if anything, you need to do.

A patch or a minor version never renames or removes a page or a field. A major version can,
and its entry says how to upgrade.

To update, unzip the new version beside this one, so nothing is overwritten, and compare:

    diff -r veriport-1.1.0 veriport-1.1.1
