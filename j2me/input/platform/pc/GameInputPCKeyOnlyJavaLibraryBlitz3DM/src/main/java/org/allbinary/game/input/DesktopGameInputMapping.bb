; jpackage org.allbinary.game.input
; jclass DesktopGameInputMapping extends PCGameInputMapping
Global DesktopGameInputMapping__sinit% = 0
Function DesktopGameInputMapping__clinit%()
    If (DesktopGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    DesktopGameInputMapping__sinit = 1
    PCGameInputMapping__clinit()
    Return 0
    Return 0
End Function
Function DesktopGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function DesktopGameInputMapping__init_0%(this%)
    PCGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DesktopGameInputMapping__initFields(this)
    Return 0
End Function
Function DesktopGameInputMapping__new_0%()
    Local this%
    DesktopGameInputMapping__clinit()
    this = jnew(jcid_DesktopGameInputMapping, jsize_DesktopGameInputMapping)
    DesktopGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DesktopGameInputMapping__m_getDefault_0%(this%)
    Return jm_getInputMapping_0(DesktopDefaultGameInputMapping__new_0())
    Return 0
    Return 0
End Function

