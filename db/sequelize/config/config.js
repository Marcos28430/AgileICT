module.exports = {
  development: {
    username: "agileict_user",
    password: "agileict_pass",
    database: "agileict_db",
    host: "127.0.0.1",
    dialect: "postgres"
  },
  test: {
    username: "agileict_user",
    password: "agileict_pass",
    database: "agileict_db_test",
    host: "127.0.0.1",
    dialect: "postgres"
  },
  production: {
    use_env_variable: "DATABASE_URL",
    dialect: "postgres"
  }
};
