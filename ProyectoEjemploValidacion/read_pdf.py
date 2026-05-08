import PyPDF2

def read_pdf(file_path):
    with open(file_path, 'rb') as file:
        reader = PyPDF2.PdfReader(file)
        text = ''
        for page in reader.pages:
            text += page.extract_text() + '\n\n'
    return text

if __name__ == '__main__':
    text = read_pdf('LAB8_2026-1.pdf')
    with open('pdf_text.txt', 'w', encoding='utf-8') as out:
        out.write(text)
