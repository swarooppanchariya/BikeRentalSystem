<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

$sql = "SELECT enquiries.id, users.name, bikes.bike_name, enquiries.message, enquiries.status
        FROM enquiries
        JOIN users ON enquiries.user_id = users.id
        JOIN bikes ON enquiries.bike_id = bikes.id
        WHERE enquiries.status='Accepted'";

$res = $conn->query($sql);

echo "ID,User Name,Bike Name,Message,Status\n";

while ($row = $res->fetch_assoc()) {
    echo $row['id'].",".$row['name'].",".$row['bike_name'].",".$row['message'].",".$row['status']."\n";
}
?>