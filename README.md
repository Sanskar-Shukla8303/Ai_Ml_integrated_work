# Content-Based Image Retrieval (CBIR) Engine

![Java](https://img.shields.io/badge/Java-Backend_API-007396?style=flat&logo=java)
![Python](https://img.shields.io/badge/Python-Computer_Vision-3776AB?style=flat&logo=python)
![JavaScript](https://img.shields.io/badge/JavaScript-Frontend-F7DF1E?style=flat&logo=javascript)

A high-dimensional reverse-image search engine built from scratch to benchmark spatial partitioning data structures against the "Curse of Dimensionality."

This project bridges classical Computer Vision (Feature Extraction) with Algorithmic Data Structures (Vector Indexing) to demonstrate how traditional $O(\log N)$ search algorithms degrade in modern AI feature spaces.

## 🚀 Features
* **Feature Extraction:** Uses Python and OpenCV to extract 3,780-dimensional Histogram of Oriented Gradients (HOG) vectors from raw images.
* **Custom Vector Indexing:** Implements a k-Dimensional Tree (KD-Tree) from scratch in Java using a Divide and Conquer paradigm.
* **Similarity Retrieval:** Utilizes a Branch and Bound k-Nearest Neighbors (k-NN) algorithm via Squared Euclidean Distance.
* **REST API & Web UI:** A lightweight Java HTTP server exposes the backend to an interactive HTML/JS frontend.

## 🧠 The Research: The Curse of Dimensionality
This project explicitly benchmarks a KD-Tree against a Brute Force linear scan in a 3,780-dimensional space.

**Finding:** As dimensions scale exponentially, the geometric distance from a query point to any splitting hyperplane approaches zero. The KD-Tree's Branch and Bound algorithm becomes mathematically unable to prune subtrees, forcing a full scan of all nodes. Due to recursive stack overhead, the $O(N)$ linear scan practically outperforms the theoretical $O(\log N)$ spatial tree.

This engine physically demonstrates why modern Generative AI and Large Language Models (LLMs) must abandon strict spatial indexing in favor of Approximate Nearest Neighbor (ANN) algorithms like HNSW or LSH.

## 🏗️ System Architecture
1. **Python Script (`extract_features.py`):** Parses `.jpg` images, standardizes them to 64x128 pixels, extracts HOG features, and saves them to a CSV dataset.
2. **Java Engine (`KDTree.java` & `LinearSearch.java`):** Parses the massive CSV into memory, builds the multidimensional binary tree, and listens for query vectors.
3. **Java API Server (`ApiServer.java`):** Handles incoming HTTP requests, executes the search, and returns JSON benchmark data.
4. **Client UI (`index.html`):** A vanilla web interface that sends query IDs and renders the matching images and execution latencies.

## 💻 How to Run Locally

### Prerequisites
* Python 3.x with OpenCV (`pip install opencv-python`)
* Java JDK 17+

### 🧠 How the System Connects (The Architecture)

If you are wondering how **Step 2** and **Step 3** work together, think of it like a restaurant:

* **Step 2: Start the Database API (The Kitchen)**
    * By running `ApiServer.java`, you are turning on the custom Java backend.
    * It loads the massive KD-Tree into your computer's memory and opens up port `8080`, waiting patiently for someone to ask it a question. It is the "brain" (or kitchen) of your project.

* **Step 3: Launch the UI (The Front Door)**
    * By opening `index.html` in your browser, you open the visual "front door" for your project. It provides the search bar and buttons.
    * **The Interaction:** When you click "Search" on the web page, Javascript sends a message (an HTTP request) to the "brain" you started in Step 2. The Java server does the heavy math and sends the matching image back to the HTML page so you can see it on screen.

> **⚠️ Important Note:** Both steps are strictly required. If you only launch the UI without starting the API, clicking the search button will return a connection error because the backend engine is offline!
## 👨‍💻 Contributors
* **Sanskar Shukla** - Architecture & Implementation