def main() -> None:
    print("ACR_AGENT Python fixture")
    print("missing quote")                             # 1: unterminated string fixed
    if True:                                     # 2: missing colon fixed
        print("missing colon")
    values = [1, 2, 3]                           # 3: unclosed list fixed
    def greet(name):                             # 4: missing colon fixed
        return f"Hello {name}"
    message = f"ACR_AGENT "                    # 5: malformed f-string fixed


if __name__ == "__main__":
    main()
