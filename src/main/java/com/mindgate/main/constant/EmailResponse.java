package com.mindgate.main.constant;

public class EmailResponse {

	public static final String STATUS_400 = "400";
	public static final String STATUS_400_MESSAGE = "Error in sending Mail! Please try again";

	public static final String SUBJECT_CONFIRMATION = "Congratulations! You Have Been Selected in the Interview";
	public static final String BODY_CONFIRMATION = "Dear " + "{candidateName}" + ",\n\n"
			+ "We are pleased to inform you that you have ben selected in the interview process for the " + "{jobTitle}"
			+ "at Mindgate Solution pvt ltd " + ".\n\n"
			+ "Our team was impressed with your skills and experience , and we believe you will be a valuable addition to our organization. \n\n"
			+ "Next steps \n"
			+ "HR team will reach out to you shortly with further details regarding your offer letter and documentation."
			+ "If you have any query in meantime, feel free to reply to this email. \n\n"
			+ "Congratualtion once again!\n\n" + "Best regards,\n" + "Mindgate Solution Pvt Ltd. \n";

	public static final String SUBJECT_INVITATION = "Invitation to Submit Required Documents for Onboarding";

	public static final String BODY_INVITATION = "Dear {candidateName},\n\n"
			+ "Congratulations once again on your selection for the {jobTitle} position at Mindgate Solution Pvt Ltd.\n\n"
			+ "To proceed with the onboarding process, we kindly request you to submit the following documents at your earliest convenience:\n\n"
			+ "- Government-issued ID proof\n" + "- Educational certificates\n"
			+ "- Recent passport-sized photographs\n" + "- Any other relevant documents\n\n"
			+ "You can email scanned copies to this address or upload them via the provided link.\n\n"
			+ "If you have any questions or need assistance, feel free to reply to this email.\n\n"
			+ "We look forward to welcoming you to our team!\n\n" + "Best regards,\n"
			+ "Mindgate Solution Pvt Ltd Recruitment Team";
	
	public static final String INTERVIEW_SUBJECT = "Invitation to Technical Interview at Mindgate Solution LTD PVT";

	public static final String INTERVIEW_BODY = "Dear [candidate_name], \n\n"
			+ "Thank you for taking the time to apply for the job at Mindgate Solutin PVT LTD\n\n"
			+ "We  are pleased to inform you that you have been shortlisted for the next stage in our hiring process-a technical interview.\n\n"
			+ "Interview Details:\n" + "- Date: [date]\n" + "- Time: 10.00 am\n"
			+ "- Duration: Approximately 30 minutes \n" + "- Mode: Google Meet\n\n" + "Google Meet Link: \n"
			+ "[meet_link]\n\n"
			+ "Please ensure you have a stable internet connection and are in a quiet environment for the interview. If you have any doubt or need to reschedule, feel free to reply on this email or contact us at xxxxxxxxxx. \n\n"
			+ "We look forward to speaking with you.\n\n" + "Best regards,\n" + "Mindgate Solution PVT. LTD. \n"
			+ "demo.mindgate@example.com.";

}
