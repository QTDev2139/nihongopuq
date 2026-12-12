function createServiceDatabase(
    databaseName,
    username,
    password,
    collectionName
) {
    const serviceDb = db.getSiblingDB(databaseName);

    serviceDb.createUser({
        user: username,
        pwd: password,
        roles: [
            {
                role: "readWrite",
                db: databaseName
            }
        ]
    });

    serviceDb.createCollection(collectionName);
}

// Course Service
createServiceDatabase(
    "course_db",
    process.env.COURSE_DB_USER,
    process.env.COURSE_DB_PASSWORD,
    "courses"
);

// AI Explanation Service
createServiceDatabase(
    "ai_db",
    process.env.AI_DB_USER,
    process.env.AI_DB_PASSWORD,
    "question_explanations"
);

// Notification Service
createServiceDatabase(
    "notification_db",
    process.env.NOTIFICATION_DB_USER,
    process.env.NOTIFICATION_DB_PASSWORD,
    "notifications"
);