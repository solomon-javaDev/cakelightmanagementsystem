# Veriport in a Spring Boot app

This puts every page in your app, with sample data, in about five minutes. It works on Spring
Boot 3.5 and 4, with Java 17 or later.

## 1. Add your engine

Your app needs Spring Web and the starter for the edition you took. Add one engine, not two.

| Edition | Add |
|---|---|
| Thymeleaf | `spring-boot-starter-thymeleaf` |
| FreeMarker | `spring-boot-starter-freemarker` |
| JTE | `gg.jte:jte-spring-boot-starter-4`, or `-3` on Boot 3, and `gg.jte.development-mode=true` in `application.properties` |

If you picked JTE on start.spring.io, check your `pom.xml` already has the starter, and add
the property if `application.properties` does not have it.

## 2. Copy the files in

Open a terminal in the folder you unzipped, the one with `pages/` in it. Change the first two
lines to your project and its package, then paste the block.

```sh all
APP=~/code/my-app          # your Spring Boot project
PKG=com.example.app        # the package your Application class is in
JAVA=$APP/src/main/java/$(echo $PKG | tr . /)
cp frameworks/VeriportModel.java frameworks/spring/VeriportPreviewController.java frameworks/spring/VeriportCsrfFields.java $JAVA/
sed -i.bak "s/^package .*;/package $PKG;/" $JAVA/Veriport*.java && rm $JAVA/Veriport*.java.bak
mkdir -p $APP/src/main/resources/static/veriport
cp pages/veriport.css $APP/src/main/resources/static/veriport/
```

Then paste the one for your edition.

```sh thymeleaf
mkdir -p $APP/src/main/resources/templates/veriport
cp pages/*.html $APP/src/main/resources/templates/veriport/
```

```sh freemarker
mkdir -p $APP/src/main/resources/templates/veriport
cp pages/*.ftlh $APP/src/main/resources/templates/veriport/
```

```sh jte
mkdir -p $APP/src/main/jte/veriport
cp pages/*.jte $APP/src/main/jte/veriport/
sed -i.bak "s/dev\.pressworks\.templates/$PKG/" $APP/src/main/jte/veriport/*.jte
rm $APP/src/main/jte/veriport/*.jte.bak
```

The last two JTE lines matter. Each JTE page names `VeriportModel` by its package, and the
model now lives in yours.

To do it by hand instead: put the three Java files in your package and change their first line
to match. Put `veriport.css` in `src/main/resources/static/veriport/`. Put the pages in
`src/main/resources/templates/veriport/`, or in `src/main/jte/veriport/` for JTE. For JTE,
also change our package to yours in the first two lines of every page.

## 3. Start your app

Start it the way you always do, and open `http://localhost:8080/veriport/`. That is the
overview. Every link and every button opens another page.

## 4. Your first real page

The preview shows every page with sample data. Now serve one from your own, starting with
`suppliers`. Paste this in the same terminal as the first block:

```sh first-page
cp frameworks/spring/VeriportPages.java $JAVA/
sed -i.bak "s/^package .*;/package $PKG;/" $JAVA/VeriportPages.java && rm $JAVA/VeriportPages.java.bak
```

Restart your app, because a new Java class needs a restart, and open
`http://localhost:8080/veriport/suppliers`. It looks the same, because `VeriportPages` still sets
the sample's values. That class is the whole pattern:

- `everyPage()` sets what every page shows, such as the brand and who is signed in. Set those
  once, from your own data, and every page your own controllers serve shows them.
- `suppliers()` starts from `everyPage()`, sets the fields this page reads, and calls `build()`.
  Replace each `sample.x()` with yours, one at a time. Anything you leave keeps the sample's value,
  so nothing is ever missing.
- To show your own things, build the page's records from them, as in
  `new VeriportModel.Supplier(...)`. `frameworks/PAGES.md` lists every record's fields in the order
  its constructor takes them, with a value from the sample. Every value is text, as it should read,
  so format dates and amounts before you pass them.
- It adds the page twice: whole as `model`, which JTE reads, and field by field, which Thymeleaf
  and FreeMarker read. Keep both lines and the same controller works in every edition.

Your page wins over the preview for its own address, so keep `VeriportPreviewController` while
you work: every other page still shows the sample. The pages link to each other by file name,
`suppliers.html`, which is why the method answers on that name too.

Every other page is the same few lines. `frameworks/PAGES.md` lists, page by page, the fields it
reads, the pages it links to and where its forms send. When the last page has its own method,
delete the preview controller.

## Before you ship a JTE app

`gg.jte.development-mode=true` reads the pages from `src/main/jte` on disk. A jar has no `src`
folder, so every page fails. For a jar, compile the pages into it with the `jte-maven-plugin`,
and use these settings instead:

```properties
gg.jte.development-mode=false
gg.jte.use-precompiled-templates=true
```

If your `pom.xml` has no `jte-maven-plugin`, add it the way JTE's documentation shows, with
`sourceDirectory` set to `src/main/jte`. start.spring.io adds it when you pick JTE.

## If something is off

- **The pages have no styling.** Open `http://localhost:8080/veriport/veriport.css`. If it
  answers 404, the stylesheet is not in `src/main/resources/static/veriport/`.
- **Some parts look unstyled and the rest look fine.** The stylesheet is an older copy. The
  pages of each version need that version's `veriport.css`, so copy the new one over the one in
  `src/main/resources/static/veriport/`. Then reload with Cmd+Shift+R, or Ctrl+Shift+R, so the
  browser drops the old one.
- **Every page answers 404, but the stylesheet loads.** The pages are not in their `veriport`
  folder. They go in `src/main/resources/templates/veriport/`, or in `src/main/jte/veriport/` for
  JTE, not one folder up. Move them, then restart the app: Spring remembers a page it could not
  find until it restarts.
- **JTE says `package dev.pressworks.templates does not exist`.** A page still names our
  package. Set `APP` and `PKG` as in the first block, then paste the JTE block again.
- **You use Spring Security.** Every form that posts carries its CSRF token. The Thymeleaf
  pages get it from `th:action`. The FreeMarker and JTE pages get it from
  `VeriportCsrfFields`, so keep that class. Keep it with Thymeleaf too: it holds each page
  until the page is complete, so nobody's first visit is cut off at a form.
  Spring Security still asks every visitor to sign in
  until you say which pages are public.

## When you are done looking

`VeriportPreviewController` is a viewer, not an application. Nothing is saved. Delete it once
your own controllers serve the pages, the way step 4 starts. Keep `VeriportModel` until your own model replaces it,
because the JTE pages need it to compile.
Keep `VeriportCsrfFields` too. It lets your forms through Spring Security.
