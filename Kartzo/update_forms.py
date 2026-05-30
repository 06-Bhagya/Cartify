import os
import re

directory = r'e:\internship pro\Kartzo\Kartzo\src\main\resources\templates'

for root, dirs, files in os.walk(directory):
    for filename in files:
        if filename.endswith('.html'):
            filepath = os.path.join(root, filename)
            with open(filepath, 'r', encoding='utf-8') as f:
                content = f.read()
            
            # replace action="/something" with th:action="@{/something}"
            # make sure to not match th:action by checking space or quote before action=
            new_content = re.sub(r'(?<=\s)action="(/[^"]*)"', r'th:action="@{\1}"', content)
            
            if new_content != content:
                with open(filepath, 'w', encoding='utf-8') as f:
                    f.write(new_content)
                print(f"Updated {filename}")
