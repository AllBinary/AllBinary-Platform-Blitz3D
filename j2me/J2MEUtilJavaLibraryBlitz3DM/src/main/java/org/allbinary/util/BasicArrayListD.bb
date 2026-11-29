; jpackage org.allbinary.util
; jclass BasicArrayListD extends BasicArrayListS
Global BasicArrayListD__sinit% = 0
Function BasicArrayListD__clinit%()
    If (BasicArrayListD__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListD__sinit = 1
    BasicArrayListS__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListD__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListD__init_0%(this%)
    BasicArrayListS__init_1(this, 7)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListD__initFields(this)
    Return 0
    Return 0
End Function
Function BasicArrayListD__new_0%()
    Local this%
    BasicArrayListD__clinit()
    this = jnew(jcid_BasicArrayListD, jsize_BasicArrayListD)
    BasicArrayListD__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

