const JobCard = ({ job }) => {
    return (
        <div className="bg-blue-200 rounded-lg p-4 shadow hover:shadow-lg transition">
            <h2 className="text-lg font-bold mb-1">
                {job.postProfile} #{job.postId}
            </h2>

            <p className="text-sm mb-2 text-gray-700">
                {job.postDesc}
            </p>

            <p className="font-medium">
                Experience: {job.reqExperience} years
            </p>

            <p className="text-sm mt-1">
                Skills: {job.postTechStack.join(", ")}
            </p>

            <div className="flex justify-end mt-2 space-x-2 text-gray-600">
                <span className="cursor-pointer">🗑️</span>
                <span className="cursor-pointer">✏️</span>
            </div>
        </div>
    );
};

export default JobCard;