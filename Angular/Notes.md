Angular : Angular is a component based frontend framework used to build dynamic single page web application using typescript

Component : A component is a reusable building block used to create user interface in single page application

Features of Angular :
    -   Component Based Architecture
    -   Open source
    -   Two-way Data binding
    -   Angular CLI
    -   Dependendy Injestion
    -   Routing

NPM : used to manager install uodate resources for angular 

Angular CLI : 
    -   Generate Project : ng new angular_app_name
    -   Run Application : ng serve
    -   build Application : ng build
    -   run tests : ng test / ng e2e
    -   generate code : ng generate component login / ng g c login


Live Reload : In Angular, Live reload is a featureof ng serve that automatically refreshes the browser whenever you save changes in your code, HTML and CSS files.


package.json : It keeps track of all the libraries your project needs and the commands to run or build your app.


Node_Modules : NPM reads that package.json file and download all those libraries from the internet into a folder name node_modules 

# summarize how node.js, NPM, Angular CLI, package.json and node_modules works together 

# Explain the basic folder structure of Angular Project 

App Component : App Component is the main component of your angular application. It is the first component that loads when the application starts 


Parent-Child Component : 
    -   A Parent-Child relationship means a component(Parent) includes another component(Child) in its template 
    -   It is achived by placing the child component selector inside the parent component's HTML

Import Keyword : It is used to bring something(like class or function) from another file or angular library into current file. 

Export Keyword : It is used to make this class available to other files. If you dont export it. you cant use it in different parts of your app


# Application Startup Flow


Index.html : This is the main file of your angular app. It loads first in the browser and act as the single page when whole application runs.

<app-root> : this is just a placeholder tag inside index.html. When the application starts, Angular looks for the selector app-root from AppComponent and replace this tag with the html content of AppComponent. 

main.ts : this is the entry point of your angular app. It tells angular which component to load first and start the application in browser.


bootstrapApplication() :  this method starts angular application by loading the root component(App Component)


Angular.json : It is a configuration  setting file that tells angular how to build, run and structure your project 


# Summarize angular loading flow 

Decorators : 
    - Decorators helps angular understand what kind of class it is - such as component, service, pipe or module
    - Decorator is a special function adds extra information(called Metadata) to a class 
    - some Example of decorators :
        -  @Component
        -  @NgModule
        -  @Injectable
        -  @Directive
        -  @Pipe


Class Deecorators : 
    -   Class Decorators are the special functions that are applied on TypeScript class to tell Angulat what that class represents 
    -   @Component is a Type of class decorator used to define a component 

Data Binding :
    - Data binding is the way to communicate between your typescript code of your component and your html view
    - Types 
        1. Interpolation (ts->html) : {{ data }}
        2. Property(ts->html) : [ property ] = "data"
        3. Event(html->ts) : ( event ) = "expression"
        4. Two-Way (html <-> ts) : [("ngModel")] = "data"








