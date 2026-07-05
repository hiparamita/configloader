###ConfigLoader — Java JSON Configuration Reader

##A Java utility that reads a JSON configuration file using Jackson, deserializes it into a typed ConfigProperties record, and writes the processed output to output.json.


##What It Does


Reads a config.json file containing database settings, app name, and feature flags
Deserializes JSON into a strongly-typed ConfigProperties Java record
Writes the processed configuration to output.json
Demonstrates real-world use of Jackson ObjectMapper with Java records



##Tech Stack

TechnologyPurpose
Java 17 Core language Jackson (jackson-databind)JSON serialization / deserialization
MavenBuild and dependency managementJava RecordsImmutable, typed config model
