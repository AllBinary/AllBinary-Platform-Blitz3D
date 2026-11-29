; jpackage org.allbinary.input.motion.button
; jclass TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory extends BaseResourceAnimationInterfaceFactoryInterfaceFactory
Global TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit% = 0
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit%()
    If (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0%()
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1(jr_str(jls_44d46de6809af66a))
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4(this, l_name, jm_createHashtable_0(StdUtil__s_getInstance_0()), jm_createHashtable_0(StdUtil__s_getInstance_0()), jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1%(p_name%)
    Local this%
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory, jsize_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory)
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    jm_initImageCache_2__hUI(this, ImageCacheFactory__s_getInstance_0(), l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI%(this%, p_imageCache%, p_level%)
    Local l_imageCache%, l_level%
    l_imageCache = p_imageCache
    l_level = p_level
    If (jm_isInitialized_0(this) <> 0) Then
        Return 0
    EndIf
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__hI(this, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI%(this%, p_level%)
    Local l_level%, l_resourceLoadingLevelFactory%
    l_level = p_level
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_level = jm_getLevel_0(jgetf_LOAD_TOUCH(l_resourceLoadingLevelFactory))) Then
        Return 1
    Else
        Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__hI(this, l_level)
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0%(this%)
    If (jm_isDefault_1__hU(Features__s_getInstance_0(), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_44d46de6809af66a "TouchButton Animations"

