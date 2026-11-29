# BoilerShop

BoilerShop is an application designed to search through user-provided product links and grab information in order to provide the best product option aligning with the consumer's interest and needs. 

## The Problem/Project Goal

When shopping online for certain products, it's easy for consumers to feel overwhelmed by the sheer number of options available on the internet. Personally, whenever I search for products such as keyboards or headsets, I often spend hours trying to find the perfect option. Many of my friends and peers have also experienced similar frustrations when shopping online, which is why I hope to develop an application that makes the process of searching for products less overwhelming. 

## MVP Scope 

- Users must be able to input multiple product URLs into the application 

- Provides a simple GUI that allows users to compare products without navigating to multiple websites  

- Users must be able to provide their own preferences for the product they are looking for in order to find the best possible match

- Must contain a ranking system of the products best suited towards the user’s interests 

## Future Plans

- Providing explanations for why the chosen product best fits the user’s interests and needs

- Design a more user-friendly and cleaner interface using Java

- Ensuring the application can handle potentially invalid URL links or missing information around the product itself while still maintaining an accurate ranking system of the choices given

## How It Works

The application utilizes Java Swing in order to construct the GUI, which allows users to enter multiple product URLS, specify their budget, and select their minimum product rating. After the user enters their given preferences and clicks the "compare" button, the application will send HTTP requests to the CartScout API in order to look through the link and retrieve the necessary product information. With the returned JSON data, the Gson library processes the information and stores the info as product objects in an arraylist. In the end, the arrayList then ranked utilizing a productranking function and is displayed accordingly in the results area. Below is a system diagram of the following program: 

<img width="854" height="903" alt="System Diagram" src="https://github.com/user-attachments/assets/c72f1346-cab3-4ddb-979c-7b4931985cc1" />

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing, Java ArrayLists, Java HttpClient, JsonObject, and Gson
- **External tools:** CartScout API

## Setup and Usage

1. Before running the application, make sure you have the following installed: 
  - Java Development Kit (JDK 26)
  - Intellij IDEA
  - Git
  - Gson Library
  - A RapidAPI account with access to the CartScout API(you need to this to run your own API Key)

2. In order to clone the repository: 
  - Copy the GitHub repository URL
  - Open Intellij IDEA
  - Select Clone Repository
  - Paste the repository URL in the area and make sure version control is "Git"
  - Select a location/folder to store the project and click "Clone".

3. Configure the JDK
  - Navigate to file -> Project Structure
  - Select Project
  - Set the Project SDK to Java 26 (This ensures you have the updated version)
  - Click Apply, then OK.

4. Install Gson (if it isn't already there)
  - Navigate to File -> Project Structure -> Libraries
  - Click the + button and select From Maven
  - Enter the following dependency: 
    ```com.google.code.gson:gson:2.11.0```
  - Add the library to the project and click Apply, then OK.

5. Configure an API Key
  - Create or login into an account through GitHub on RapidAPI through this link: [CartScout API] (https://rapidapi.com/veselinveselinov06/api/cartscout-api)
  - Locate the CartScout API and subscribe to the free plan(so you don't pay for anything)
  - Now, once you have the free subscription, head over to your workspace and you should see the CartScout API at the bottom.
  - Once you click on CartScout API, head over to extract_product_api_v1 endpoint. Then, on the side, you should see four different tabs. Click the tab on the bottom and you should be able to copy and paste the RapidAPI key from there. Here is a screenshot below for some direction: 

  <img width="235" height="748" alt="Screenshot 2026-11-28 at 10 48 37 PM" src="https://github.com/user-attachments/assets/c4138a85-9adb-4250-8f33-46b51e470d3c" />
  
  - Then, head back to IntelliJ and navigate to Run -> Edit Configurations
  - Head to the top left, click Add New Configuration -> Give it a name -> add Main Default package in the main class area
  - Locate the environmental variables section and add the following environment variable: 
    ```CARTSCOUT_API_KEY=YOUR_API_KEY```
  - Make sure to replace YOUR_API_KEY with the actual API key you generated
  - Click Apply, then OK

6. Run the Application
  - Navigate to the Main.java file in Intellij and run the main method
  - After you run the main method, a window will open where you can enter your product URLs and enter preferences for budget and minimum rating
  - After, click the "compare" button and you will eventually be able the view the ranked products in the bottom area(you may have to wait a couple seconds before the results show up).

The clear button is also available in case the user needs to reset the application and begin a new comparison

Here is an example of the program running and its corresponding output: 

<img width="1512" height="906" alt="Screenshot 2026-11-28 at 7 49 03 PM" src="https://github.com/user-attachments/assets/c1d15f95-2440-48a6-bda7-d3a5c2f9a92f" />

For context, the program accepted three different amazon links of different painting products and picked the one that fit in the budget of the user preference + minimum rating.

## Demo

[Video Walkthrough] (https://www.youtube.com/watch?v=NslUFLrIjNE)

## Roadmap

- [X] Access the CartScout API, retrieve an API key, and develop ProductInfo file by making a function that retrieves info from the product URL links
- [X] Develop a Product and Preferences file where information from the urls can be stored inside class objects
- [X] Develop ranking algorithm in order to sort through the products and give back the best possible option based on chosen preferences from the user
- [X] Develop the Java Swing interface through repeated testing within the IntelliJ terminal
- [X] Add functionality to each of the buttons within the interface, including "enter" keys from the urlField
- [X] Include added functionality that prevents duplicate and invalid product links (Implemented Schedule Feature)
- [ ] Provide written explanations for why a certain product was chosen
- [ ] Enhance the program to scour through the internet to look for URL links itself rather than user-provided links
- [ ] Build off the previous goal to add more preferences, such as specific brand, product, and site.      

## Author

Siddharth Doupaty, https://github.com/sid12180
