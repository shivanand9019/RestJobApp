import { useState } from "react";
import api from "../services/api";

const TECH_STACK = [
    "Java", "Spring", "Hibernate",
    "Python", "Django", "Flask",
    "JavaScript", "TypeScript",
    "Angular", "React", "Node.js",
    "Express", "MongoDB", "MySQL",
    "PostgreSQL", "Docker", "AWS"
];

const AddJob = () => {
    const [formData, setFormData] = useState({
        postId: "",
        postProfile: "",
        postDesc: "",
        requiredExp: "",
        postSkillSet: []
    });

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({ ...prev, [name]: value }));
    };

    const handleSkillChange = (skill) => {
        setFormData(prev => ({
            ...prev,
            postSkillSet: prev.postSkillSet.includes(skill)
                ? prev.postSkillSet.filter(s => s !== skill)
                : [...prev.postSkillSet, skill]
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await api.post("/addJob", {
                ...formData,
                postId: Number(formData.postId),
                requiredExp: Number(formData.requiredExp)
            });

            alert("Job added successfully ✅");

            setFormData({
                postId: "",
                postProfile: "",
                postDesc: "",
                requiredExp: "",
                postSkillSet: []
            });

        } catch (err) {
            console.error(err);
            alert("Failed to add job ❌");
        }
    };

    return (
        <div className="max-w-4xl mx-auto p-6">
            <h2 className="text-2xl font-bold mb-6">Add Job</h2>

            <form onSubmit={handleSubmit} className="space-y-4">

                {/* Post ID */}
                <input
                    type="number"
                    name="postId"
                    placeholder="Post ID"
                    value={formData.postId}
                    onChange={handleChange}
                    required
                    className="input"
                />

                {/* Profile */}
                <input
                    type="text"
                    name="postProfile"
                    placeholder="Job Profile"
                    value={formData.postProfile}
                    onChange={handleChange}
                    required
                    className="input"
                />

                {/* Description */}
                <textarea
                    name="postDesc"
                    placeholder="Job Description"
                    value={formData.postDesc}
                    onChange={handleChange}
                    required
                    rows="4"
                    className="input"
                />

                {/* Experience */}
                <input
                    type="number"
                    name="requiredExp"
                    placeholder="Required Experience (years)"
                    value={formData.requiredExp}
                    onChange={handleChange}
                    required
                    className="input"
                />

                {/* Skill Set */}
                <div>
                    <p className="font-medium mb-2">Tech Stack</p>
                    <div className="grid grid-cols-2 sm:grid-cols-3 gap-2">
                        {TECH_STACK.map(skill => (
                            <label
                                key={skill}
                                className={`flex items-center gap-2 border p-2 rounded cursor-pointer
                  ${formData.postSkillSet.includes(skill)
                                    ? "bg-blue-500 text-white"
                                    : "bg-white"}`}
                            >
                                <input
                                    type="checkbox"
                                    checked={formData.postSkillSet.includes(skill)}
                                    onChange={() => handleSkillChange(skill)}
                                    className="hidden"
                                />
                                {skill}
                            </label>
                        ))}
                    </div>
                </div>

                {/* Submit */}
                <button
                    type="submit"
                    className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700"
                >
                    Add Job
                </button>
            </form>
        </div>
    );
};

export default AddJob;