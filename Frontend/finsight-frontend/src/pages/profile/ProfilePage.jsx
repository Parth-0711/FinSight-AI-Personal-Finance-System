import { useEffect, useState } from "react";

import DashboardLayout from "../../components/layout/DashboardLayout";
import { getProfile } from "../../services/profileService";

function ProfilePage() {

  const [user, setUser] =
    useState(null);

  useEffect(() => {
    loadProfile();
  }, []);

  const loadProfile = async () => {

    try {

      const data =
        await getProfile();

      setUser(data);

    } catch (error) {

      console.log(error);

    }
  };

  if (!user) {
    return <p>Loading...</p>;
  }

  return (

    <DashboardLayout>

      <h2 className="mb-4">
        My Profile
      </h2>

      <div
        className="card p-4"
        style={{ maxWidth: "600px" }}
      >

        <h4 className="mb-3">
          User Information
        </h4>

        <p>
          <strong>Name:</strong>{" "}
          {user.name}
        </p>

        <p>
          <strong>Email:</strong>{" "}
          {user.email}
        </p>

        <p>
          <strong>Role:</strong>{" "}
          {user.role}
        </p>

      </div>

    </DashboardLayout>
  );
}

export default ProfilePage;