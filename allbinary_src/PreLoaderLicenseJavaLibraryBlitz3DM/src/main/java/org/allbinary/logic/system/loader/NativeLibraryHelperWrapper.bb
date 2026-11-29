; jpackage org.allbinary.logic.system.loader
; jclass NativeLibraryHelperWrapper extends Object
; jfield NativeLibraryHelperWrapper libraryName loader anyType
Global NativeLibraryHelperWrapper__sinit% = 0
Function NativeLibraryHelperWrapper__clinit%()
    If (NativeLibraryHelperWrapper__sinit <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelperWrapper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__init_1%(this%, p_libraryName%)
    Local l_libraryName%
    l_libraryName = p_libraryName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelperWrapper__initFields(this)
    jm_setLibraryName_1__hS(this, l_libraryName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__new_1%(p_libraryName%)
    Local this%
    NativeLibraryHelperWrapper__clinit()
    this = jnew(jcid_NativeLibraryHelperWrapper, jsize_NativeLibraryHelperWrapper)
    NativeLibraryHelperWrapper__init_1(this, p_libraryName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NativeLibraryHelperWrapper__m_load_0%(this%)
    Local l_params%, l_classes%, l_myClass%, l_constructor%, l_commonStrings%, l_method%
    l_params = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_params, 0, jm_getLibraryName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_classes = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_classes, 0, jr_classNameOf(jm_getLibraryName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelperWrapper__uset_loader(this, NativeLibraryClassLoader__new_1(jm_getClassLoader_0(jr_classNameOf(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_myClass = jm_loadClass_1__hS(NativeLibraryHelperWrapper__uget_loader(this), jr_str(jls_3b15847f1c53e1cd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_constructor = jm_getConstructor_1__hA(l_myClass, l_classes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelperWrapper__uset_anyType(this, jm_newInstance_1__hA(l_constructor, l_params))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_method = jm_getMethod_2__hSN(jr_classNameOf(NativeLibraryHelperWrapper__uget_anyType(this)), jgetf_LOAD(l_commonStrings), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_invoke_2__hON(l_method, NativeLibraryHelperWrapper__uget_anyType(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__m_unload_0%(this%)
    NativeLibraryHelperWrapper__uset_anyType(this, 0)
    NativeLibraryHelperWrapper__uset_loader(this, 0)
    System__s_gc_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    System__s_gc_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_ccc60275d05bd55e), jr_strOf(jm_getLibraryName_0(this)))
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__m_getLibraryName_0%(this%)
    Return NativeLibraryHelperWrapper__uget_libraryName(this)
    Return 0
    Return 0
End Function
Function NativeLibraryHelperWrapper__m_setLibraryName_1__pS%(this%, p_libraryName%)
    Local l_libraryName%
    l_libraryName = p_libraryName
    NativeLibraryHelperWrapper__uset_libraryName(this, l_libraryName)
    Return 0
    Return 0
End Function
; jstr jls_3b15847f1c53e1cd "dynamic.NativeLibraryHelper"
; jstr jls_ccc60275d05bd55e "Library: "

