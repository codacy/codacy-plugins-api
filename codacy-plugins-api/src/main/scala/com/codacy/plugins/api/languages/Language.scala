package com.codacy.plugins.api.languages

sealed abstract class Language(val extensions: Set[String], val files: Set[String] = Set.empty[String]) {
  self: Product =>
  val name: String = self.productPrefix

  override def toString: String = name
}

object Languages {

  lazy val extensionsByLanguage: Map[Language, Set[String]] = LanguagesImpl.extensionsByLanguageImpl

  lazy val filenamesByLanguage: Map[Language, Set[String]] = LanguagesImpl.filenamesByLanguageImpl

  lazy val languageByExtension: Map[String, Language] = LanguagesImpl.languageByExtensionImpl

  lazy val languageByFilename: Map[String, Language] = LanguagesImpl.languageByFilenameImpl

  def extensions(language: Language): Option[Set[String]] = extensionsByLanguage.get(language)

  def filenames(language: Language): Option[Set[String]] = filenamesByLanguage.get(language)

  def fromName(name: String): Option[Language] = all.find(lang => name.equalsIgnoreCase(lang.name))

  def forPath(filePath: String,
              customExtensions: List[(Language, Seq[String])] = List.empty[(Language, Seq[String])]): Option[Language] =
    LanguagesImpl.forPathImpl(filePath, customExtensions)

  def filter(files: Set[String],
             languages: Set[Language],
             customExtensions: Map[Language, Set[String]] = Map.empty[Language, Set[String]]): Set[String] = {
    val allExtensions = languages.flatMap { language =>
      customExtensions.getOrElse(language, Set.empty) ++
        extensionsByLanguage.getOrElse(language, Set.empty)
    }

    files.filter(file => allExtensions.exists(e => file.endsWith(e)))
  }

  val all: Set[Language] = Set(Javascript,
                               Scala,
                               CSS,
                               PHP,
                               Python,
                               Ruby,
                               Crystal,
                               Java,
                               CoffeeScript,
                               Swift,
                               CPP,
                               C,
                               Shell,
                               TypeScript,
                               Dockerfile,
                               SQL,
                               TSQL,
                               PLSQL,
                               JSON,
                               SASS,
                               LESS,
                               Go,
                               JSP,
                               Velocity,
                               XML,
                               Apex,
                               Elixir,
                               Clojure,
                               Rust,
                               Haskell,
                               Erlang,
                               YAML,
                               Dart,
                               Elm,
                               HTML,
                               Groovy,
                               VisualForce,
                               Perl,
                               CSharp,
                               VisualBasic,
                               `Objective C`,
                               FSharp,
                               Cobol,
                               Fortran,
                               R,
                               Scratch,
                               Lua,
                               Lisp,
                               Prolog,
                               Julia,
                               Kotlin,
                               Powershell,
                               Solidity,
                               OCaml,
                               Markdown,
                               ABAP,
                               Terraform,
                               Bicep)

  // Support startdate: Always
  case object Javascript
      extends Language(extensions = Set(".js", ".jsx", ".jsm", ".vue", ".mjs", ".cjs"),
                       files = Set("package.json", "package-lock.json", "yarn.lock", "pnpm-lock.yaml", "bun.lock"))

  case object Scala extends Language(extensions = Set(".scala"), files = Set("build.sbt.lock"))

  case object CSS extends Language(extensions = Set(".css"))

  case object PHP extends Language(extensions = Set(".php"), files = Set("composer.lock"))

  case object Python
      extends Language(extensions = Set(".py"),
                       files = Set("Pipfile.lock", "requirements.txt", "poetry.lock", "uv.lock"))

  // Support startdate: 31 August 2015
  case object Ruby
      extends Language(extensions = Set(".rb", ".gemspec", ".podspec", ".jbuilder", ".rake", ".opal"),
                       files = Set("Gemfile",
                                   "Gemfile.lock",
                                   "config.ru",
                                   "Rakefile",
                                   "Capfile",
                                   "Guardfile",
                                   "Podfile",
                                   "Thorfile",
                                   "Vagrantfile",
                                   "Berksfile",
                                   "Cheffile",
                                   "Vagabondfile",
                                   "Fastfile"))

  case object Java extends Language(extensions = Set(".java"), files = Set("gradle.lockfile", "pom.xml"))

  case object CoffeeScript extends Language(extensions = Set(".coffee"))

  // Support startdate: 27 June 2016
  case object Swift extends Language(extensions = Set(".swift"), files = Set("Package.resolved", "Podfile.lock"))

  // Support startdate: 18 July 2016
  case object CPP extends Language(extensions = Set(".cpp", ".hpp", ".cc", ".cxx", ".ino"), files = Set("conan.lock"))

  case object C extends Language(extensions = Set(".c", ".h"), files = Set("conan.lock"))

  case object Shell extends Language(extensions = Set(".sh", ".bash"))

  // Support startdate: 24 November 2016
  case object TypeScript
      extends Language(extensions = Set(".ts", ".tsx", ".mts", ".cts"),
                       files = Set("package.json", "package-lock.json", "yarn.lock"))

  // Support startdate: December 2016
  case object Dockerfile extends Language(extensions = Set(".dockerfile"), files = Set("Dockerfile"))

  // Support startdate: January 2017
  case object SQL extends Language(extensions = Set(".sql"))

  // Support startdate: November 2019
  case object TSQL extends Language(extensions = Set(".tsql"))

  case object PLSQL
      extends Language(
        extensions = Set(".trg", // Triggers
                         ".prc",
                         ".fnc", // Standalone Procedures and Functions
                         ".pld", // Oracle*Forms
                         ".pls",
                         ".plh",
                         ".plb", // Packages
                         ".pck",
                         ".pks",
                         ".pkh",
                         ".pkb", // Packages
                         ".typ",
                         ".tyb", // Object Types
                         ".tps",
                         ".tpb" // Object Types
        ))

  // Support startdate: February 2017
  case object JSON extends Language(extensions = Set(".json"))

  case object SASS extends Language(extensions = Set(".scss"))

  case object LESS extends Language(extensions = Set(".less"))

  // Support startdate: March 2017
  case object Go extends Language(extensions = Set(".go"), files = Set("go.mod", "go.sum"))

  case object JSP extends Language(extensions = Set(".jsp"))

  case object Velocity extends Language(extensions = Set(".vm"))

  case object XML extends Language(extensions = Set(".xml", ".xsl", ".wsdl", ".pom"))

  case object Apex extends Language(extensions = Set(".cls", ".trigger"))

  // Support startdate: April 2017
  case object VisualForce extends Language(extensions = Set(".component", ".page"))

  // Support startdate: May 2017
  case object CSharp
      extends Language(extensions = Set(".cs"),
                       files = Set(".deps.json",
                                   "packages.lock.json",
                                   "packages.config",
                                   "Directory.Packages.props",
                                   "Packages.props"))

  // Support startdate: September 2017
  case object Kotlin extends Language(extensions = Set(".kt", ".kts"))

  // Support startdate: June 2018
  case object Elixir extends Language(extensions = Set(".ex", ".exs"), files = Set("mix.lock"))

  // Support startdate: September 2018
  case object Markdown
      extends Language(extensions = Set(".md", ".markdown", ".mdown", ".mkdn", ".mkd", ".mdwn", ".mkdown", ".ron"))

// Support startdate: October 2018
  case object Powershell
      extends Language(extensions = Set(".ps1", ".psc1", ".psd1", ".psm1", ".ps1xml", ".pssc", ".cdxml", ".clixml"))

  // Support startdate: December 2018
  case object Crystal extends Language(extensions = Set(".cr"))

  // Support startdate: November 2019
  case object Cobol extends Language(extensions = Set(".cbl", ".cob"))

  // Support startdate: November 2019
  case object Groovy extends Language(extensions = Set(".groovy"))

  // Support startdate: November 2019
  case object ABAP extends Language(extensions = Set(".abap"))

  // Support startdate: February 2020
  case object VisualBasic extends Language(extensions = Set(".vb"))

  // Support startdate: November 2020
  case object `Objective C` extends Language(extensions = Set(".m"))

  // Support startdate: March 2021
  case object YAML
      extends Language(extensions = Set(".yaml", ".yml", ".env"),
                       files =
                         Set(".env", ".env.production", ".env.prod", ".env.staging", ".env.dev", ".env.development"))

  case object Terraform extends Language(extensions = Set(".tf"))

  case object Bicep extends Language(extensions = Set(".bicep"))

  // Support startdate: January 2022
  case object Dart extends Language(extensions = Set(".dart"), files = Set("pubspec.lock"))

  // Support startdate: October 2023
  case object Rust extends Language(extensions = Set(".rs", ".rlib"), files = Set("Cargo.lock"))

  // Soon

  case object Clojure extends Language(extensions = Set(".clj", ".cljs", ".cljc", ".edn"))

  case object Haskell extends Language(extensions = Set(".hs", ".lhs"))

  case object Erlang
      extends Language(extensions = Set(".erl", ".hrl", ".es", ".escript"), files = Set("rebar.config", "rebar.lock"))

  case object Elm extends Language(extensions = Set(".elm"), files = Set("elm.json", "elm-package.json"))

  case object HTML extends Language(extensions = Set(".html", ".htm", ".xhtml"))

  // Others

  case object Perl
      extends Language(extensions = Set(".pl", ".pm", ".pod", ".perl", ".t"),
                       files = Set("cpanfile", "cpanfile.snapshot"))

  case object FSharp extends Language(extensions = Set(".fs", ".fsi", ".fsx"), files = Set("paket.lock"))

  case object Fortran extends Language(extensions = Set(".f90", ".f95", ".f03", ".f", ".for", ".f77", ".f08"))

  case object R extends Language(extensions = Set(".r", ".rd", ".rsx"), files = Set("renv.lock", ".Rprofile"))

  case object Scratch
      extends Language(extensions = Set(".scratch", ".sb", ".sprite", ".sb2", ".sprite2", ".sb3", ".sprite3"))

  case object Lua extends Language(extensions = Set(".lua", ".luau"))

  case object Lisp extends Language(extensions = Set(".asd", ".el", ".lsp", ".lisp", ".cl"))

  case object Prolog extends Language(extensions = Set(".P", ".swipl", ".pro", ".prolog"))

  case object Julia extends Language(extensions = Set(".jl"), files = Set("Manifest.toml", "Project.toml"))

  case object OCaml extends Language(extensions = Set(".ml", ".mli", ".mly", ".mll"), files = Set("dune-project"))

  case object Solidity extends Language(extensions = Set(".sol"))

}
