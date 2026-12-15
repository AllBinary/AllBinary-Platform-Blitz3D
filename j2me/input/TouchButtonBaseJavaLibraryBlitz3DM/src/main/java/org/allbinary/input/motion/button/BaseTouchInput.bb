; jpackage org.allbinary.input.motion.button
; jclass BaseTouchInput extends Object
; jfield BaseTouchInput commonStrings basicArrayListUtil
Global BaseTouchInput__sinit% = 0
Function BaseTouchInput__clinit%()
    If (BaseTouchInput__sinit <> 0) Then
        Return 0
    EndIf
    BaseTouchInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseTouchInput__initFields%(this%)
    BaseTouchInput__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseTouchInput__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseTouchInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseTouchInput__initFields(this)
    Return 0
    Return 0
End Function
Function BaseTouchInput__new_0%()
    Local this%
    BaseTouchInput__clinit()
    this = jnew(jcid_BaseTouchInput, jsize_BaseTouchInput)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseTouchInput__m_getList_0%(this%)
    Return jm_getImmutableInstance_0(BaseTouchInput__uget_basicArrayListUtil(this))
    Return 0
    Return 0
End Function
Function BaseTouchInput__m_toString_0%(this%)
    Return jm_getName_0(jr_classOfObject(this))
    Return 0
    Return 0
End Function

