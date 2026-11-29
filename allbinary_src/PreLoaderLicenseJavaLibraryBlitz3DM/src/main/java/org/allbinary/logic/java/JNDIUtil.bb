; jpackage org.allbinary.logic.java
; jclass JNDIUtil extends Object
Global JNDIUtil__sinit% = 0
Function JNDIUtil__clinit%()
    If (JNDIUtil__sinit <> 0) Then
        Return 0
    EndIf
    JNDIUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function JNDIUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function JNDIUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return JNDIUtil__initFields(this)
    Return 0
End Function
Function JNDIUtil__new_0%()
    Local this%
    JNDIUtil__clinit()
    this = jnew(jcid_JNDIUtil, jsize_JNDIUtil)
    JNDIUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

