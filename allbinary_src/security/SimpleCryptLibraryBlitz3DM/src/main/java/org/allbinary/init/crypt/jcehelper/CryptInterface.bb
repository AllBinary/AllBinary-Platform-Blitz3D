; jpackage org.allbinary.init.crypt.jcehelper
; jinterface CryptInterface
; jabstract CryptInterface encrypt_1
; jabstract CryptInterface decrypt_1
Global CryptInterface__sinit% = 0
Function CryptInterface__clinit%()
    If (CryptInterface__sinit <> 0) Then
        Return 0
    EndIf
    CryptInterface__sinit = 1
    Return 0
    Return 0
End Function

