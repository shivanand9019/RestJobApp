const Navbar = () => {
    return (
        <div className="bg-blue-400 px-6 py-3 flex justify-between items-center">
            <h1 className="text-xl font-semibold text-black">
                Job Portal
            </h1>

            <div className="space-x-4">
                <a href="/" className="text-black hover:underline">Home</a>
                <a href="/addjob" className="text-black hover:underline">Add Job</a>
                <a href="https://github.com/shivanand9019" className="text-black hover:underline">Contact Us</a>
            </div>
        </div>
    );
};

export default Navbar;