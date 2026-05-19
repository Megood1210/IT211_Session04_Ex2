| Tiêu chí        | POST                 | PUT                                            |
|-----------------|----------------------|------------------------------------------------|
| Mục đích        | Tạo tài nguyên mới   | Cập nhật hoặc thay thế tài nguyên đã tồn tại   |
| Idempotent      | Không idempotent     | Idempotent                                     |
| Khi nào dùng    | Khi server tự tạo ID | Khi client biết ID của tài nguyên cần cập nhật |

Đồng nghiệp B đúng vì yêu cầu bài toán là tạo mới đơn hàng và server tự sinh orderId
+Nghĩa là client không biết trước ID của đơn hàng.