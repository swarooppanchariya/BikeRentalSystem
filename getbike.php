<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

$sql = "SELECT * FROM bikes";
$result = $conn->query($sql);

if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        echo $row['id'] . "||" .
             $row['bike_name'] . "||" .
             $row['brand'] . "||" .
             $row['price'] . "||" .
             $row['availability'] . "||" .
             $row['description'] . "||" .
             $row['image'] . "\n";
    }
} else {
    echo "EMPTY";
}
?>