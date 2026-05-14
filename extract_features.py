import cv2
import os
import csv

def extract_hog_features(image_path):

    img = cv2.imread(image_path, cv2.IMREAD_GRAYSCALE)
    if img is None:
        print(f"Skipping unreadable file: {image_path}")
        return None


    img = cv2.resize(img, (64, 128))


    hog = cv2.HOGDescriptor()


    features = hog.compute(img)


    return features.flatten().tolist()

def process_images(image_folder, output_csv):
    print(f"Scanning folder: {image_folder}")


    with open(output_csv, mode='w', newline='') as file:
        writer = csv.writer(file)
        processed_count = 0


        for filename in os.listdir(image_folder):
            if filename.lower().endswith(('.png', '.jpg', '.jpeg')):
                img_path = os.path.join(image_folder, filename)


                vector = extract_hog_features(img_path)

                if vector is not None:

                    writer.writerow(vector)
                    processed_count += 1

        print(f"Success! Extracted features from {processed_count} images.")
        if processed_count > 0:
            print(f"NOTE: Your feature vectors have {len(vector)} dimensions.")


IMAGE_FOLDER = "my_images"
OUTPUT_FILE = r"C:\Users\sansk\IdeaProjects\VectorSearchEngine\Dataset\real_images_features.csv"


if not os.path.exists(IMAGE_FOLDER):
    os.makedirs(IMAGE_FOLDER)
    print(f"Created empty folder '{IMAGE_FOLDER}'. Put some images inside and run again!")
else:
    output_dir = os.path.dirname(OUTPUT_FILE)
    if not os.path.exists(output_dir):
        os.makedirs(output_dir)

    process_images(IMAGE_FOLDER, OUTPUT_FILE)