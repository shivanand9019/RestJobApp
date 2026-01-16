import JobCard from "./JobCard";

const JobGrid = ({ jobs }) => {
    return (
        <div className="grid gap-6 px-6
                    grid-cols-1
                    sm:grid-cols-2
                    lg:grid-cols-3">
            {jobs.map((job) => (
                <JobCard key={job.id} job={job} />
            ))}
        </div>
    );
};

export default JobGrid;