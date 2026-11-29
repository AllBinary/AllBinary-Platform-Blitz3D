; jpackage org.allbinary.game.input
; jclass MotionJ2MEGameInputMapping extends J2MEGameInputMapping
Global MotionJ2MEGameInputMapping__sinit% = 0
Function MotionJ2MEGameInputMapping__clinit%()
    If (MotionJ2MEGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    MotionJ2MEGameInputMapping__sinit = 1
    J2MEGameInputMapping__clinit()
    Return 0
    Return 0
End Function
Function MotionJ2MEGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionJ2MEGameInputMapping__init_0%(this%)
    J2MEGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MotionJ2MEGameInputMapping__initFields(this)
    Return 0
End Function
Function MotionJ2MEGameInputMapping__new_0%()
    Local this%
    MotionJ2MEGameInputMapping__clinit()
    this = jnew(jcid_MotionJ2MEGameInputMapping, jsize_MotionJ2MEGameInputMapping)
    MotionJ2MEGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionJ2MEGameInputMapping__m_getDefault_0%(this%)
    Return jm_getInputMapping_0(MotionJ2MEDefaultGameInputMapping__new_0())
    Return 0
    Return 0
End Function

