; jpackage org.allbinary.util
; jclass ABHashtable extends Hashtable
Global ABHashtable__sinit% = 0
Function ABHashtable__clinit%()
    If (ABHashtable__sinit <> 0) Then
        Return 0
    EndIf
    ABHashtable__sinit = 1
    Hashtable__clinit()
    Return 0
    Return 0
End Function
Function ABHashtable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABHashtable__init_1%(this%, p_initialCapacity%)
    Local l_initialCapacity%
    l_initialCapacity = p_initialCapacity
    Hashtable__init_1(this, l_initialCapacity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABHashtable__initFields(this)
    Return 0
    Return 0
End Function
Function ABHashtable__new_1%(p_initialCapacity%)
    Local this%
    ABHashtable__clinit()
    this = jnew(jcid_ABHashtable, jsize_ABHashtable)
    ABHashtable__init_1(this, p_initialCapacity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABHashtable__init_0%(this%)
    Hashtable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABHashtable__initFields(this)
    Return 0
    Return 0
End Function
Function ABHashtable__new_0%()
    Local this%
    ABHashtable__clinit()
    this = jnew(jcid_ABHashtable, jsize_ABHashtable)
    ABHashtable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

