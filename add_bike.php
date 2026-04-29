<?php
include "db.php";

$bike_name = $_POST['bike_name'];
$brand = $_POST['brand'];
$price = $_POST['price'];
$availability = $_POST['availability'];
$description = $_POST['description'];
$image = $_POST['image'];

$sql = "INSERT INTO bikes (bike_name, brand, price, availability, description, image)
        VALUES ('$bike_name', '$brand', '$price', '$availability', '$description', '$image')";

if ($conn->query($sql) === TRUE) {
    echo "SUCCESS";
} else {
    echo "ERROR: " . $conn->error;
}
?>