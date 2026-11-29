; jpackage org.allbinary.logic.util.cache
; jclass CachePolicy extends Object
; jfield CachePolicy name maxTime maxSize
Global CachePolicy__sinit% = 0
Function CachePolicy__clinit%()
    If (CachePolicy__sinit <> 0) Then
        Return 0
    EndIf
    CachePolicy__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CachePolicy__initFields%(this%)
    Return 0
    Return 0
End Function
Function CachePolicy__init_3%(this%, p_name%, p_maxTime%, p_maxSize%)
    Local l_name%, l_maxTime%, l_maxSize%
    l_name = p_name
    l_maxTime = p_maxTime
    l_maxSize = p_maxSize
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicy__initFields(this)
    CachePolicy__uset_name(this, l_name)
    jm_setMaxTime_1__hL(this, l_maxTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxSize_1__hL(this, l_maxSize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CachePolicy__new_3%(p_name%, p_maxTime%, p_maxSize%)
    Local this%
    CachePolicy__clinit()
    this = jnew(jcid_CachePolicy, jsize_CachePolicy)
    CachePolicy__init_3(this, p_name, p_maxTime, p_maxSize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CachePolicy__m_getMaxTime_0%(this%)
    Return CachePolicy__uget_maxTime(this)
    Return 0
    Return 0
End Function
Function CachePolicy__m_setMaxTime_1__pL%(this%, p_maxTime%)
    Local l_maxTime%
    l_maxTime = p_maxTime
    CachePolicy__uset_maxTime(this, l_maxTime)
    Return 0
    Return 0
End Function
Function CachePolicy__m_getMaxSize_0%(this%)
    Return CachePolicy__uget_maxSize(this)
    Return 0
    Return 0
End Function
Function CachePolicy__m_setMaxSize_1__pL%(this%, p_maxSize%)
    Local l_maxSize%
    l_maxSize = p_maxSize
    CachePolicy__uset_maxSize(this, l_maxSize)
    Return 0
    Return 0
End Function
Function CachePolicy__m_getName_0%(this%)
    Return CachePolicy__uget_name(this)
    Return 0
    Return 0
End Function

