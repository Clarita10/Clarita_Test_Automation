# API Automation Alfagift


## Project Structure

- `controller`: Mengatur pemanggilan ke service layer dan menjadi titik awal untuk pengujian
- `service`: Berisi Rest Assured logic untuk mengambil data dari API.
- `model`: Menyimpan POJO yang memetakan payload respons API.
- `controller/PersonControllerTest`: Melakukan validasi end-to-end untuk endpoint persons.

## Tested Endpoint

```
https://fakerapi.it/api/v2/persons?_quantity=10&_gender=male&_birthday_start=1990-01-01&_birthday_end=2000-12-31
```

The test validates that:

1. The `total` field equals the requested quantity (`10`).
2. Every returned person has the expected gender (`male`).
3. Each birthday falls between the requested `birthday_start` and `birthday_end`.

## How to Run

```bash
cd "{directory project}"
mvn test
```

Link record test : 
`https://drive.google.com/file/d/1RnpEQILhDebgLEjHDQkwOr-fhvcxrzqL/view?usp=drive_link`







