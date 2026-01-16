import api from "./api.js";

export const getJobs = () => api.get("/jobPosts");

