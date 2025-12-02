public class LeaveRequest {
    public int leaveId;
    public int empId;
    public String leaveType;
    public String status;

    public LeaveRequest(int leaveId, int empId, String leaveType, String status) {
        this.leaveId = leaveId;
        this.empId = empId;
        this.leaveType = leaveType;
        this.status = status;
    }
}
