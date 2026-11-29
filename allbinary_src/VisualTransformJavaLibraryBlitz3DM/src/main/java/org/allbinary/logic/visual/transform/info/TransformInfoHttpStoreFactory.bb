; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpStoreFactory extends Object implements TransformInfoFactoryInterface
Global TransformInfoHttpStoreFactory__sinit% = 0
Global TransformInfoHttpStoreFactory__sv_instance% = 0
Function TransformInfoHttpStoreFactory__sget_instance%()
    TransformInfoHttpStoreFactory__clinit()
    Return TransformInfoHttpStoreFactory__sv_instance
    Return 0
End Function
Function TransformInfoHttpStoreFactory__sset_instance%(v%)
    TransformInfoHttpStoreFactory__clinit()
    TransformInfoHttpStoreFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoHttpStoreFactory__clinit%()
    If (TransformInfoHttpStoreFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStoreFactory__sinit = 1
    Object__clinit()
    TransformInfoHttpStoreFactory__sv_instance = TransformInfoHttpStoreFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreFactory__s_getInstance_0%()
    TransformInfoHttpStoreFactory__clinit()
    Return TransformInfoHttpStoreFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStoreFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreFactory__new_0%()
    Local this%
    TransformInfoHttpStoreFactory__clinit()
    this = jnew(jcid_TransformInfoHttpStoreFactory, jsize_TransformInfoHttpStoreFactory)
    TransformInfoHttpStoreFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpStoreFactory__m_getInstance_3__pOOO%(this%, p_databaseHashMap%, p_propertiesHashMap%, p_pageContext%)
    Local l_databaseHashMap%, l_propertiesHashMap%, l_pageContext%
    l_databaseHashMap = p_databaseHashMap
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Return TransformInfoHttpStore__new_3(l_databaseHashMap, l_propertiesHashMap, l_pageContext)
    Return 0
    Return 0
End Function

