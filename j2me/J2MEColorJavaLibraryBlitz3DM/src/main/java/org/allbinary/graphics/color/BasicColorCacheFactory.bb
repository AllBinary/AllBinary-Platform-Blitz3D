; jpackage org.allbinary.graphics.color
; jclass BasicColorCacheFactory extends Object
; jfield BasicColorCacheFactory hashtable
Global BasicColorCacheFactory__sinit% = 0
Global BasicColorCacheFactory__sv_instance% = 0
Function BasicColorCacheFactory__sget_instance%()
    BasicColorCacheFactory__clinit()
    Return BasicColorCacheFactory__sv_instance
    Return 0
End Function
Function BasicColorCacheFactory__sset_instance%(v%)
    BasicColorCacheFactory__clinit()
    BasicColorCacheFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicColorCacheFactory__clinit%()
    If (BasicColorCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorCacheFactory__sinit = 1
    Object__clinit()
    BasicColorCacheFactory__sv_instance = BasicColorCacheFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicColorCacheFactory__initFields%(this%)
    BasicColorCacheFactory__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorCacheFactory__s_getInstance_0%()
    BasicColorCacheFactory__clinit()
    Return BasicColorCacheFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicColorCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicColorCacheFactory__new_0%()
    Local this%
    BasicColorCacheFactory__clinit()
    this = jnew(jcid_BasicColorCacheFactory, jsize_BasicColorCacheFactory)
    BasicColorCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorCacheFactory__m_add_1__pO%(this%, p_basicDefaultColor%)
    Local l_basicDefaultColor%
    l_basicDefaultColor = p_basicDefaultColor
    jm_put_2__hOO__xInteger_BasicColor(BasicColorCacheFactory__uget_hashtable(this), Integer__new_1(jm_intValue_0(l_basicDefaultColor)), l_basicDefaultColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorCacheFactory__m_getAndOrCreate_1__pO%(this%, p_integer%)
    Local l_integer%, l_basicColor%
    l_integer = p_integer
    l_basicColor = jm_get_1__hO__xInteger(BasicColorCacheFactory__uget_hashtable(this), l_integer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_basicColor = 0) Then
        l_basicColor = jm_createInstance_1__hI(BasicColorFactory__s_getInstance_0(), jm_intValue_0(l_integer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO__xInteger_BasicColor(BasicColorCacheFactory__uget_hashtable(this), l_integer, l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_basicColor
    Return 0
    Return 0
End Function

