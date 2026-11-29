; jpackage org.allbinary.android.activity
; jinterface SimpleProgressActivityInterface
; jabstract SimpleProgressActivityInterface runOnUiThread_1
; jabstract SimpleProgressActivityInterface onSetProgress_2
; jabstract SimpleProgressActivityInterface onDismissProgress_1
; jabstract SimpleProgressActivityInterface onShowProgress_2
Global SimpleProgressActivityInterface__sinit% = 0
Function SimpleProgressActivityInterface__clinit%()
    If (SimpleProgressActivityInterface__sinit <> 0) Then
        Return 0
    EndIf
    SimpleProgressActivityInterface__sinit = 1
    Return 0
    Return 0
End Function

