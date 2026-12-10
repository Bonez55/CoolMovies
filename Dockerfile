FROM cockroachdb/cockroach
EXPOSE 26257
EXPOSE 8080

CMD ["start-single-node", "--insecure"]