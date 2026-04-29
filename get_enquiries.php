<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

$sql = "SELECT enquiries.id, users.name, bikes.bike_name, enquiries.message, enquiries.status
        FROM enquiries
        JOIN users ON enquiries.user_id = users.id
        JOIN bikes ON enquiries.bike_id = bikes.id";

$res = $conn->query($sql);

while ($row = $res->fetch_assoc()) {
    echo $row['id']." | ".$row['name']." | ".$row['bike_name']." | ".$row['message']." | ".$row['status']."\n";
}
?>