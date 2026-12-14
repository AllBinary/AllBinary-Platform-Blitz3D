; jpackage org.allbinary.graphics.color
; jclass SmallBasicColorCacheFactory extends Object
; jfield SmallBasicColorCacheFactory SIZE INDEX_TO_COLOR BASIC_COLOR_ARRAY colorIndex
Global SmallBasicColorCacheFactory__sinit% = 0
Global SmallBasicColorCacheFactory__sv_instance% = 0
Function SmallBasicColorCacheFactory__sget_instance%()
    SmallBasicColorCacheFactory__clinit()
    Return SmallBasicColorCacheFactory__sv_instance
    Return 0
End Function
Function SmallBasicColorCacheFactory__sset_instance%(v%)
    SmallBasicColorCacheFactory__clinit()
    SmallBasicColorCacheFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SmallBasicColorCacheFactory__clinit%()
    If (SmallBasicColorCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__sinit = 1
    Object__clinit()
    SmallBasicColorCacheFactory__sv_instance = SmallBasicColorCacheFactory__new_0()
    Return 0
    Return 0
End Function
Function SmallBasicColorCacheFactory__initFields%(this%)
    SmallBasicColorCacheFactory__uset_SIZE(this, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__uset_INDEX_TO_COLOR(this, jr_newArray(SmallBasicColorCacheFactory__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__uset_BASIC_COLOR_ARRAY(this, jr_newArray(SmallBasicColorCacheFactory__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__uset_colorIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallBasicColorCacheFactory__s_getInstance_0%()
    SmallBasicColorCacheFactory__clinit()
    Return SmallBasicColorCacheFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SmallBasicColorCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SmallBasicColorCacheFactory__new_0%()
    Local this%
    SmallBasicColorCacheFactory__clinit()
    this = jnew(jcid_SmallBasicColorCacheFactory, jsize_SmallBasicColorCacheFactory)
    SmallBasicColorCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SmallBasicColorCacheFactory__m_add_1__pO%(this%, p_basicDefaultColor%)
    Local l_basicDefaultColor%
    l_basicDefaultColor = p_basicDefaultColor
    jr_aset(SmallBasicColorCacheFactory__uget_BASIC_COLOR_ARRAY(this), SmallBasicColorCacheFactory__uget_colorIndex(this), l_basicDefaultColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(SmallBasicColorCacheFactory__uget_INDEX_TO_COLOR(this), SmallBasicColorCacheFactory__uget_colorIndex(this), jm_intValue_0(l_basicDefaultColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallBasicColorCacheFactory__uset_colorIndex(this, (SmallBasicColorCacheFactory__uget_colorIndex(this) + 1))
    Return 0
    Return 0
End Function
Function SmallBasicColorCacheFactory__m_getAndOrCreate_1__pI%(this%, p_colorAsInt%)
    Local l_colorAsInt%, l_basicColor%, l_index%, jfirst_N66862%, l_ALPHA_MASK%
    l_colorAsInt = p_colorAsInt
    l_basicColor = 0
    l_index = 0
    jfirst_N66862 = 1
    Repeat
        If (Not jfirst_N66862) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66862 = 0
        If (Not (l_index < SmallBasicColorCacheFactory__uget_SIZE(this))) Then
            Exit
        EndIf
        If (jr_aget(SmallBasicColorCacheFactory__uget_INDEX_TO_COLOR(this), l_index) = l_colorAsInt) Then
            Return jr_aget(SmallBasicColorCacheFactory__uget_BASIC_COLOR_ARRAY(this), l_index)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ALPHA_MASK = $FF000000
    l_basicColor = jm_createInstanceAN_3__hIIS(BasicColorFactory__s_getInstance_0(), ((l_colorAsInt And l_ALPHA_MASK)), ((l_colorAsInt And 16777215)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_basicColor
    Return 0
    Return 0
End Function

