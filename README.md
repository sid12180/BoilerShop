# BoilerShop

BoilerShop is an application designed to search through user-provided product links and grab information in order to provide the best product option aligning with the consumer's interest and needs. 

## The Problem/Project Goal

When shopping online for certain products, it's easy for consumers to feel overwhelmed by the sheer number of options available on the internet. Personally, whenever I search for products such as keyboards or headsets, I often spend hours trying to find the perfect option. Many of my friends and peers have also experienced similar frustrations when shopping online, which is why I hope to develop an application that makes the process of searching for products less overwhelming. 

## MVP Scope 

- Users must be able to input multiple product URLs into the application 

- The application must display information about each product, such as prices, ratings, and  descriptions 

- Users must be able to provide their own preferences for the product they are looking for in order to find the best possible match

- Must contain a ranking system of the products best suited towards the user’s interests 

## Future Plans

- Providing explanations for why the chosen product best fits the user’s interests and needs

- Design a more user-friendly and cleaner interface using Java

- Ensuring the application can handle potentially invalid URL links or missing information around the product itself while still maintaining an accurate ranking system of the choices given

## How It Works

The application utilizes Java Swing in order to construct the GUI, which allows users to enter multiple product URLS, specify their budget, and select their minimum product rating. After the user enters their given preferences and clicks the "compare" button, the application will send HTTP requests to the CartScout API in order to look through the link and retrieve the necessary product information. With the returned JSON data, the Gson library processes the information and stores the info as product objects in an arraylist. In the end, the arrayList then ranked utilizing a productranking function and is displayed accordingly in the results area. Below is a system diagram of the following program: 

![BoilerShop SystemDiagram](System <img width="854" height="903" alt="System Diagram" src="https://github.com/user-attachments/assets/c72f1346-cab3-4ddb-979c-7b4931985cc1" />

Diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing, Java ArrayLists, Java HttpClient, JsonObject, and Gson
- **External tools:** CartScout API

## Setup and Usage



## Roadmap



## Author

