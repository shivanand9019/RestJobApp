import { useEffect, useState } from "react";
import { getJobs } from "../services/api";
import SearchBar from "../components/SearchBar";
import JobGrid from "../components/JobGrid";
import api from "../services/api.js";

const Home = () => {
    const [jobs, setJobs] = useState([]);
    const [loading,setLoading] = useState(true);
    const [search, setSearch] = useState("");
    useEffect(() => {
        getJobs().then(res => {
            console.log(res.data);
            setJobs(res.data);
        })

            .catch((err) => {
                console.error("Backend Error:",
                    err);
            })
            .finally(()=> setLoading(false));

    }, []);
    if(loading){
        return <p className="text-center mt-10"> Loading jobs.....</p>;
    }

    const filteredJobs = jobs.filter(job =>
        job.postProfile.toLowerCase().includes(search.toLowerCase())
    );

    return (
        <>
            <SearchBar value={search} onChange={setSearch} />
            <JobGrid jobs={filteredJobs} />
        </>
    );
};

export default Home;