from eclipse-temurin:21-jdk
COPY src/readString.java .
RUN javac readString.java
CMD ["java", "readString"]
