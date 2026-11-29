; jpackage org.allbinary.logic.util.cache
; jclass CacheType extends Object
; jfield CacheType vendor type
Global CacheType__sinit% = 0
Function CacheType__clinit%()
    If (CacheType__sinit <> 0) Then
        Return 0
    EndIf
    CacheType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CacheType__initFields%(this%)
    Return 0
    Return 0
End Function
Function CacheType__init_2%(this%, p_vendor%, p_type%)
    Local l_vendor%, l_type%
    l_vendor = p_vendor
    l_type = p_type
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CacheType__initFields(this)
    CacheType__uset_vendor(this, l_vendor)
    CacheType__uset_type(this, l_type)
    Return 0
    Return 0
End Function
Function CacheType__new_2%(p_vendor%, p_type%)
    Local this%
    CacheType__clinit()
    this = jnew(jcid_CacheType, jsize_CacheType)
    CacheType__init_2(this, p_vendor, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CacheType__m_getVendor_0%(this%)
    Return CacheType__uget_vendor(this)
    Return 0
    Return 0
End Function
Function CacheType__m_getType_0%(this%)
    Return CacheType__uget_type(this)
    Return 0
    Return 0
End Function
Function CacheType__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88a0129609ea2186))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getVendor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88e2548255c473af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_88a0129609ea2186 "CacheType: Vendor: "
; jstr jls_88e2548255c473af " Type: "

