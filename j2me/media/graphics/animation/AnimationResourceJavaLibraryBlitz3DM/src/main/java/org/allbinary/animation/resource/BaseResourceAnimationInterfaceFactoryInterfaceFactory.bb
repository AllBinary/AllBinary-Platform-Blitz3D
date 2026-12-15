; jpackage org.allbinary.animation.resource
; jclass BaseResourceAnimationInterfaceFactoryInterfaceFactory extends Object implements FeatureResourceAnimationInterfaceFactoryInterface
; jfield BaseResourceAnimationInterfaceFactoryInterfaceFactory logUtil commonStrings hashtable rectangleHashtable rectangleArrayOfArraysHashtable name initialized
Global BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit% = 0
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit%()
    If (BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__initFields%(this%)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4%(this%, p_name%, p_hashtable%, p_rectangleHashtable%, p_rectangleArrayHashtable%)
    Local l_name%, l_hashtable%, l_rectangleHashtable%, l_rectangleArrayHashtable%
    l_name = p_name
    l_hashtable = p_hashtable
    l_rectangleHashtable = p_rectangleHashtable
    l_rectangleArrayHashtable = p_rectangleArrayHashtable
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__initFields(this)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_hashtable(this, l_hashtable)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_rectangleHashtable(this, l_rectangleHashtable)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_rectangleArrayOfArraysHashtable(this, l_rectangleArrayHashtable)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__new_4%(p_name%, p_hashtable%, p_rectangleHashtable%, p_rectangleArrayHashtable%)
    Local this%
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_BaseResourceAnimationInterfaceFactoryInterfaceFactory, jsize_BaseResourceAnimationInterfaceFactoryInterfaceFactory)
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4(this, p_name, p_hashtable, p_rectangleHashtable, p_rectangleArrayHashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getName_0%(this%)
    Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_name(this)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%, l_commonStrings%
    l_level = p_level
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_128e3b4510c4ca40)), jm_toString_0(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable(this)))), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInitialized_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int%(this%, p_imageCache%, p_level%)
    Local l_imageCache%, l_level%
    l_imageCache = p_imageCache
    l_level = p_level
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_add_2__pSO__xString_BasicAnimationInterfaceFactoryInterface%(this%, p_resource%, p_animationInterfaceFactoryInterface%)
    Local l_resource%, l_animationInterfaceFactoryInterface%
    l_resource = p_resource
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    If (jm_containsKey_1__hO__xAny(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable(this), l_resource) <> 0) Then
        jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0f509f828d26db73)), l_resource))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_put_2__hSO__xString_BasicAnimationInterfaceFactoryInterface(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable(this), l_resource, l_animationInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS%(this%, p_resource%)
    Local l_resource%, l_basicAnimationInterfaceFactoryInterfaceCanBeNull%
    l_resource = p_resource
    l_basicAnimationInterfaceFactoryInterfaceCanBeNull = jm_get_1__hS(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_basicAnimationInterfaceFactoryInterfaceCanBeNull = 0) Then
        Return NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY()
    EndIf
    Return l_basicAnimationInterfaceFactoryInterfaceCanBeNull
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS%(this%, p_resource%)
    Local l_resource%, l_rectangleCanBeNull%
    l_resource = p_resource
    l_rectangleCanBeNull = jm_get_1__hS(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_rectangleCanBeNull = 0) Then
        Return RectangleFactory__sget_SINGLETON()
    EndIf
    Return l_rectangleCanBeNull
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangle_2__pSO__xString_Rectangle%(this%, p_resource%, p_rectangle%)
    Local l_resource%, l_rectangle%
    l_resource = p_resource
    l_rectangle = p_rectangle
    jm_put_2__hSO__xString_Rectangle(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable(this), l_resource, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArrays_1__pS%(this%, p_resource%)
    Local l_resource%, l_valueCanBeNull%, l_rectangleArrayOfArrays%
    l_resource = p_resource
    l_valueCanBeNull = jm_get_1__hS(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_valueCanBeNull <> 0) Then
        l_rectangleArrayOfArrays = l_valueCanBeNull
        Return l_rectangleArrayOfArrays
    Else
        Return RectangleFactory__sget_ARRAY_OF_ARRAYS()
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangleArrayOfArrays_2__pSA__xString_RectangleAA%(this%, p_resource%, p_rectangleArrayOfArrays%)
    Local l_resource%, l_rectangleArrayOfArrays%
    l_resource = p_resource
    l_rectangleArrayOfArrays = p_rectangleArrayOfArrays
    jm_put_2__hSA__xString_RectangleAA(BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable(this), l_resource, l_rectangleArrayOfArrays)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI%(this%, p_level%)
    Local l_level%, l_resourceLoadingLevelFactory%
    l_level = p_level
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_level = jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory))) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(jr_classOfObject(this))), jgetf_SEMICOLON(CommonSeps__s_getInstance_0())), jgetf_SPACE(CommonSeps__s_getInstance_0())), BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_name(this)))
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getHashtable_0%(this%)
    Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleHashtable_0%(this%)
    Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable(this)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArraysHashtable_0%(this%)
    Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable(this)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_setInitialized_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_initialized(this, l_initialized)
    Return 0
    Return 0
End Function
Function BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isInitialized_0%(this%)
    Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_initialized(this)
    Return 0
    Return 0
End Function
; jstr jls_0f509f828d26db73 "Resource Already Created: "
; jstr jls_128e3b4510c4ca40 "Available List of Animations: "

