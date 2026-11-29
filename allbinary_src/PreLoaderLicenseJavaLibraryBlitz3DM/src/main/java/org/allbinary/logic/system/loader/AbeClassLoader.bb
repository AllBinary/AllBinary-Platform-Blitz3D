; jpackage org.allbinary.logic.system.loader
; jclass AbeClassLoader extends ClassLoader
; jfield AbeClassLoader logUtil abCryptUtil LOAD_CLASS ENCRYPTED_EXTENSION key
Global AbeClassLoader__sinit% = 0
Global AbeClassLoader__sv_classes% = 0
Function AbeClassLoader__sget_classes%()
    AbeClassLoader__clinit()
    Return AbeClassLoader__sv_classes
    Return 0
End Function
Function AbeClassLoader__sset_classes%(v%)
    AbeClassLoader__clinit()
    AbeClassLoader__sv_classes = v
    Return v
    Return 0
End Function
Global AbeClassLoader__sv_PATH% = 0
Function AbeClassLoader__sget_PATH%()
    AbeClassLoader__clinit()
    Return AbeClassLoader__sv_PATH
    Return 0
End Function
Function AbeClassLoader__sset_PATH%(v%)
    AbeClassLoader__clinit()
    AbeClassLoader__sv_PATH = v
    Return v
    Return 0
End Function
Function AbeClassLoader__clinit%()
    If (AbeClassLoader__sinit <> 0) Then
        Return 0
    EndIf
    AbeClassLoader__sinit = 1
    ClassLoader__clinit()
    AbeClassLoader__sv_classes = jm_createHashMap_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AbeClassLoader__initFields%(this%)
    AbeClassLoader__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClassLoader__uset_abCryptUtil(this, AbCryptUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClassLoader__uset_LOAD_CLASS(this, jr_str(jls_df9e1f96a6c8d807))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClassLoader__uset_ENCRYPTED_EXTENSION(this, jr_concat(jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()), jr_str(jls_900150983cd24fb0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClassLoader__init_2%(this%, p_parent%, p_key%)
    Local l_parent%, l_key%
    l_parent = p_parent
    l_key = p_key
    ClassLoader__init_1(this, l_parent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClassLoader__initFields(this)
    AbeClassLoader__uset_key(this, l_key)
    AbeClassLoader__sset_PATH(jr_concat(URLGLOBALS__s_getWebappPath_0(), jr_str(jls_6374b1126b892f95)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClassLoader__new_2%(p_parent%, p_key%)
    Local this%
    AbeClassLoader__clinit()
    this = jnew(jcid_AbeClassLoader, jsize_AbeClassLoader)
    AbeClassLoader__init_2(this, p_parent, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeClassLoader__m_findLoadedClass1_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Return jm_get_1__hS(AbeClassLoader__sget_classes(), l_name)
    Return 0
    Return 0
End Function
Function AbeClassLoader__m_loadClass_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Return jm_loadClass_2__hSZ(this, l_name, 0)
    Return 0
    Return 0
End Function
Function AbeClassLoader__m_loadClass_2__pSZ%(this%, p_name%, p_resolve%)
    Local l_name%, l_resolve%, l_loadedWith%, l_logBuffer%, l_myClass%, l_normalClass%, jt_0%
    Local l_e%, jt_1%, jt_2%, l_classBytes%, jt_3%
    l_name = p_name
    l_resolve = p_resolve
    l_loadedWith = jr_str(jls_0a96963556f7a842)
    l_logBuffer = LogBuffer__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_myClass = jm_findLoadedClass1_1__hS(this, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_myClass = 0) Then
            Repeat
                l_loadedWith = jr_str(jls_1e69f4ab77b5498d)
                l_normalClass = ClassLoader__m_loadClass_2__hSZ(this, l_name, l_resolve)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_normalClass <> 0) Then
                    Return l_normalClass
                EndIf
                Exit
            Forever
            jt_0 = (jexc <> 0)
            If jt_0 Then
                jt_0 = (jr_catch(jcid_ClassNotFoundException))
            EndIf
            If jt_0 Then
                l_e = jexc
                jexc = 0
                jm_add_1__hU(l_logBuffer, LogFactory__s_getInstance_4__hSOSU(jr_concat(jr_concat(jr_concat(jr_str(jls_0a0860b8163a2c72), l_name), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this), l_e))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jt_1 = (jexc <> 0)
                If jt_1 Then
                    jt_1 = (jr_catch(jcid_Exception))
                EndIf
                If jt_1 Then
                    l_e = jexc
                    jexc = 0
                    jm_add_1__hU(l_logBuffer, LogFactory__s_getInstance_4__hSOSU(jr_concat(jr_concat(jr_concat(jr_str(jls_0a0860b8163a2c72), l_name), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this), l_e))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jt_2 = (jexc <> 0)
                    If jt_2 Then
                        jt_2 = (jr_catch(jcid_NoClassDefFoundError))
                    EndIf
                    If jt_2 Then
                        l_e = jexc
                        jexc = 0
                        jm_add_1__hU(l_logBuffer, LogFactory__s_getInstanceF_3__hSOS(jr_concat(jr_concat(jr_concat(jr_str(jls_0c916680df3c8ed0), l_name), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
            If (jexc <> 0) Then
                Exit
            EndIf
            l_classBytes = jm_loadClassBytesFromFile_1__hS(this, l_name)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_classBytes = 0) Then
                jthrow(ClassNotFoundException__new_1(jr_concat(jr_concat(jr_concat(jr_str(jls_b00cba5f2a0d9e61), l_name), jr_str(jls_e8ce9245bd0ca00d)), jr_str(jls_4f92cd7b48a238f3))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_myClass = AbeClassLoader__u_defineClass_4__hSAII(this, l_name, l_classBytes, 0, jr_alen(l_classBytes))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_myClass = 0) Then
                jthrow(ClassNotFoundException__new_1(jr_concat(jr_concat(jr_concat(jr_str(jls_490e3add158ce952), l_name), jr_str(jls_e8ce9245bd0ca00d)), jr_str(jls_4f92cd7b48a238f3))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_put_2__hSO(AbeClassLoader__sget_classes(), l_name, l_myClass)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hU(l_logBuffer, LogFactory__s_getInstanceF_3__hSOS(jr_concat(jr_concat(jr_concat(jr_str(jls_12b5239265414a25), l_name), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbeClassLoader__u_resolveClass_1__hO(this, l_myClass)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_myClass
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_logAll_0(l_logBuffer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_53d28b175be1ee86), l_name), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClassLoader__m_loadClassBytesFromFile_1__pS%(this%, p_name%)
    Local l_name%, l_in%, l_cname%, l_decrypted%, jt_0%, l_e%, jt_1%, l_loadedWith%, jt_2%
    l_name = p_name
    l_in = 0
    l_cname = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_cname = jr_concat(jr_concat(AbeClassLoader__sget_PATH(), String__m_replaceChar_2(l_name, 46, jgetf_SEPARATORCHAR(AbPathData__s_getInstance_0()))), AbeClassLoader__uget_ENCRYPTED_EXTENSION(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_in = FileInputStream__new_1(l_cname)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decrypted = jm_decrypt_2__hOS(AbeClassLoader__uget_abCryptUtil(this), l_in, AbeClassLoader__uget_key(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_decrypted
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_IOException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_6d626e1386b41bbc), l_name), jr_str(jls_beed8eead8aad0eb)), l_cname), jr_str(jls_f0c8cc3aa1d5c556), jr_str(jls_4f92cd7b48a238f3), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_close_1__hO(StreamUtil__s_getInstance_0(), l_in)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_loadedWith = jr_str(jls_4f92cd7b48a238f3)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_8c04208418cf34ee), l_name), jr_str(jls_beed8eead8aad0eb)), l_cname), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, jr_str(jls_4f92cd7b48a238f3), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_NoClassDefFoundError))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                l_loadedWith = jr_str(jls_4f92cd7b48a238f3)
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_d758226fb09bd943), l_name), jr_str(jls_beed8eead8aad0eb)), l_cname), jr_str(jls_e8ce9245bd0ca00d)), l_loadedWith), this, jr_str(jls_4f92cd7b48a238f3))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AbeClassLoader__m_oldLoadClass_2__pSZ%(this%, p_name%, p_resolve%)
    Local l_name%, l_resolve%, l_loadedWith%, l_myClass%, l_normalClass%, jt_0%, l_e%, jt_1%
    Local jt_2%, l_classBytes%, jt_3%
    l_name = p_name
    l_resolve = p_resolve
    l_loadedWith = jr_str(jls_0a96963556f7a842)
    Repeat
        l_myClass = jm_findLoadedClass1_1__hS(this, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_myClass = 0) Then
            Repeat
                l_loadedWith = jr_str(jls_1e69f4ab77b5498d)
                l_normalClass = ClassLoader__m_loadClass_2__hSZ(this, l_name, l_resolve)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_normalClass <> 0) Then
                    Return l_normalClass
                EndIf
                Exit
            Forever
            jt_0 = (jexc <> 0)
            If jt_0 Then
                jt_0 = (jr_catch(jcid_ClassNotFoundException))
            EndIf
            If jt_0 Then
                l_e = jexc
                jexc = 0
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_89d78b0cdca671b0), l_name), jr_str(jls_4d124200de69a0ba)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                jt_1 = (jexc <> 0)
                If jt_1 Then
                    jt_1 = (jr_catch(jcid_Exception))
                EndIf
                If jt_1 Then
                    l_e = jexc
                    jexc = 0
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_89d78b0cdca671b0), l_name), jr_str(jls_4d124200de69a0ba)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Else
                    jt_2 = (jexc <> 0)
                    If jt_2 Then
                        jt_2 = (jr_catch(jcid_NoClassDefFoundError))
                    EndIf
                    If jt_2 Then
                        l_e = jexc
                        jexc = 0
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_89d78b0cdca671b0), l_name), jr_str(jls_4d124200de69a0ba)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
            If (jexc <> 0) Then
                Exit
            EndIf
            l_loadedWith = jr_str(jls_4f92cd7b48a238f3)
            l_classBytes = jm_loadClassBytesFromFile_1__hS(this, l_name)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_classBytes = 0) Then
                jthrow(ClassNotFoundException__new_1(jr_concat(jr_str(jls_e28ad2e7e80a1391), l_name)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_myClass = AbeClassLoader__u_defineClass_4__hSAII(this, l_name, l_classBytes, 0, jr_alen(l_classBytes))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_myClass = 0) Then
                jthrow(ClassNotFoundException__new_1(jr_concat(jr_str(jls_89bea0068c57ca5a), l_name)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_put_2__hSO(AbeClassLoader__sget_classes(), l_name, l_myClass)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbeClassLoader__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_12b5239265414a25), l_name), jr_str(jls_4d124200de69a0ba)), l_loadedWith), this, AbeClassLoader__uget_LOAD_CLASS(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        AbeClassLoader__u_resolveClass_1__hO(this, l_myClass)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_myClass
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(AbeClassLoader__uget_logUtil(this), jr_concat(jr_str(jls_53d28b175be1ee86), l_name), jr_str(jls_f0c8cc3aa1d5c556), AbeClassLoader__uget_LOAD_CLASS(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0a0860b8163a2c72 "Failed to Load Class: "
; jstr jls_0a96963556f7a842 "findLoadedClass1"
; jstr jls_0c916680df3c8ed0 "NoClassDefFoundError Failed Loaded Class: "
; jstr jls_12b5239265414a25 "Already Loaded: "
; jstr jls_1e69f4ab77b5498d "super.loadClass"
; jstr jls_490e3add158ce952 "My Class Not Defineable for: "
; jstr jls_4d124200de69a0ba " with: "
; jstr jls_4f92cd7b48a238f3 "loadClassBytes"
; jstr jls_53d28b175be1ee86 "Failure loading: "
; jstr jls_6374b1126b892f95 "WEB-INF/classes/"
; jstr jls_6d626e1386b41bbc "(Before LogBuffer Output) Failure loading Encrypted: "
; jstr jls_89bea0068c57ca5a "Class Not Defineable for: "
; jstr jls_89d78b0cdca671b0 "Failed Loaded Class: "
; jstr jls_8c04208418cf34ee "(Before LogBuffer Output) Failed to Loaded Class: "
; jstr jls_900150983cd24fb0 "abc"
; jstr jls_b00cba5f2a0d9e61 "My Bytes not loaded for: "
; jstr jls_beed8eead8aad0eb " File: "
; jstr jls_d758226fb09bd943 "(Before LogBuffer Output) NoClassDefFoundError Failed Loaded Class: "
; jstr jls_df9e1f96a6c8d807 "loadClass"
; jstr jls_e28ad2e7e80a1391 "Bytes not loaded for: "
; jstr jls_e8ce9245bd0ca00d "~000Awith: "
; jstr jls_f0c8cc3aa1d5c556 "AbeClassLoader"

