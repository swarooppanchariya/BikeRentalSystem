<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

$user_id = $_GET['user_id'] ?? '';

if ($user_id == '') {
    echo "";
    exit;
}

$sql = "SELECT enquiries.id, bikes.bike_name, enquiries.message, enquiries.status
        FROM enquiries
        JOIN bikes ON enquiries.bike_id = bikes.id
        WHERE enquiries.user_id = '$user_id'";

$res = $conn->query($sql);

while ($row = $res->fetch_assoc()) {
    echo $row['id']."||".$row['bike_name']."||".$row['message']."||".$row['status']."\n";
}
?>