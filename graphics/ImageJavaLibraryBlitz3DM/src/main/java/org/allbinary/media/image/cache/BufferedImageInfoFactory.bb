; jpackage org.allbinary.media.image.cache
; jclass BufferedImageInfoFactory extends Object
Global BufferedImageInfoFactory__sinit% = 0
Global BufferedImageInfoFactory__sv_hashMap% = 0
Function BufferedImageInfoFactory__sget_hashMap%()
    BufferedImageInfoFactory__clinit()
    Return BufferedImageInfoFactory__sv_hashMap
    Return 0
End Function
Function BufferedImageInfoFactory__sset_hashMap%(v%)
    BufferedImageInfoFactory__clinit()
    BufferedImageInfoFactory__sv_hashMap = v
    Return v
    Return 0
End Function
Function BufferedImageInfoFactory__clinit%()
    If (BufferedImageInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageInfoFactory__sinit = 1
    Object__clinit()
    BufferedImageInfoFactory__sv_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BufferedImageInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImageInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImageInfoFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BufferedImageInfoFactory__new_0%()
    Local this%
    BufferedImageInfoFactory__clinit()
    this = jnew(jcid_BufferedImageInfoFactory, jsize_BufferedImageInfoFactory)
    BufferedImageInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageInfoFactory__s_getInstance_3__pIII%(p_width%, p_height%, p_type%)
    Local l_width%, l_height%, l_type%, l_stringbuffer%, l_key%, l_bufferedImageInfo%
    BufferedImageInfoFactory__clinit()
    l_width = p_width
    l_height = p_height
    l_type = p_type
    l_stringbuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringbuffer, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringbuffer, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringbuffer, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_key = jm_toString_0(l_stringbuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageInfo = jm_get_1__hS(BufferedImageInfoFactory__sget_hashMap(), l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_bufferedImageInfo = 0) Then
        l_bufferedImageInfo = BufferedImageInfo__new_3(l_width, l_height, l_type)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSO(BufferedImageInfoFactory__sget_hashMap(), l_key, l_bufferedImageInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_bufferedImageInfo
    Return 0
    Return 0
End Function

