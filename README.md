<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Receipt Calculator: Collects two item descriptions and prices and prints receipt totals.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Collects two item descriptions and prices and prints receipt totals. It asks its questions in small pop-up windows and prints the answer to the console.

This is a revision exercise.

## See it in action

<p align="center">
  <img src="docs/images/demo.webp" width="640" alt="Animated walkthrough: 4 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-01.png" width="360" alt="Input window asking &quot;Please enter the discription for item 1&quot; with &quot;Notebook&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-02.png" width="360" alt="Input window asking &quot;Please enter the discription for item 2&quot; with &quot;Pen&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Please enter the discription for item 1” Sample answer: <code>Notebook</code></td>
    <td align="center"><b>Step 2.</b> It asks “Please enter the discription for item 2” Sample answer: <code>Pen</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-03.png" width="360" alt="Input window asking &quot;Please enter the price for item 1&quot; with &quot;35&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-04.png" width="360" alt="Input window asking &quot;Please enter the price for item 2&quot; with &quot;12&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Please enter the price for item 1” Sample answer: <code>35</code></td>
    <td align="center"><b>Step 4.</b> It asks “Please enter the price for item 2” Sample answer: <code>12</code></td>
  </tr>
</table>

What it prints:

```text
Choose and Spend
 123 pisese rd
 sundowner
000-000 0000

Notebook        R35
Pen     R12
******************************
SubTotal        R47.0
VAT (15%)       R0.0031914893617021275
Grand Total     R47.003191489361704
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Build and run

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" calulations.Calulations
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `calulations.Calulations`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Known limitations

- VAT formula is incorrect; hard-coded shop contact details need replacement.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE / Swing. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: ['1.8'].

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
