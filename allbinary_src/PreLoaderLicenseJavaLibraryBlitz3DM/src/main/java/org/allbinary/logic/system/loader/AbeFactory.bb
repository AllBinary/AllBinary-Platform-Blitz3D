; jpackage org.allbinary.logic.system.loader
; jclass AbeFactory extends Object
; jfield AbeFactory logUtil useCustomLoader
Global AbeFactory__sinit% = 0
Global AbeFactory__sv_instance% = 0
Function AbeFactory__sget_instance%()
    AbeFactory__clinit()
    Return AbeFactory__sv_instance
    Return 0
End Function
Function AbeFactory__sset_instance%(v%)
    AbeFactory__clinit()
    AbeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AbeFactory__clinit%()
    If (AbeFactory__sinit <> 0) Then
        Return 0
    EndIf
    AbeFactory__sinit = 1
    Object__clinit()
    AbeFactory__sv_instance = AbeFactory__new_0()
    Return 0
    Return 0
End Function
Function AbeFactory__initFields%(this%)
    AbeFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeFactory__uset_useCustomLoader(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeFactory__s_getInstance_0%()
    AbeFactory__clinit()
    Return AbeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AbeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AbeFactory__new_0%()
    Local this%
    AbeFactory__clinit()
    this = jnew(jcid_AbeFactory, jsize_AbeFactory)
    AbeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeFactory__m_getInstance_2__pOS%(this%, p_abeClientInformation%, p_className%)
    Local l_abeClientInformation%, l_className%, jt_0%, l_e%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_className = p_className
    Repeat
        Return jm_newInstance_0(jm_getClass_2__hOS(this, l_abeClientInformation, l_className))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jr_concat(jr_str(jls_afee40bd8b2a4ef6), l_className), this, jr_str(jls_05101fc4955e5dc4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jr_concat(jr_str(jls_afee40bd8b2a4ef6), l_className), this, jr_str(jls_05101fc4955e5dc4), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeFactory__m_getInstance_4__pOSAA%(this%, p_abeClientInformation%, p_className%, p_classes%, p_params%)
    Local l_abeClientInformation%, l_className%, l_classes%, l_params%, l_constructor%, l_parent%
    Local l_loader%, l_myClass%, jt_0%, l_e%, l_stringBuffer%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_className = p_className
    l_classes = p_classes
    l_params = p_params
    l_constructor = 0
    Repeat
        l_parent = WebappClassLoaderInfo__s_getLoader_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AbeFactory__uget_useCustomLoader(this) <> 0) Then
            l_loader = AbeClassLoader__new_2(l_parent, jm_getKey_2__hOS(AbKeys__s_getInstance_0(), l_abeClientInformation, l_className))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_myClass = jm_loadClass_1__hS(l_loader, l_className)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_constructor = jm_getConstructor_1__hA(l_myClass, l_classes)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_newInstance_1__hA(l_constructor, l_params)
        Else
            l_myClass = jm_loadClass_1__hS(l_parent, l_className)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_constructor = jm_getConstructor_1__hA(l_myClass, l_classes)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_newInstance_1__hA(l_constructor, l_params)
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_afee40bd8b2a4ef6))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_className)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, ConstructorUtil__s_view_2__hOS(l_constructor, jgetf_NEW_LINE(CommonSeps__s_getInstance_0())))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_a66db97fce20be10), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_afee40bd8b2a4ef6))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, l_className)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, ConstructorUtil__s_view_2__hOS(l_constructor, jgetf_NEW_LINE(CommonSeps__s_getInstance_0())))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_a66db97fce20be10), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeFactory__m_getClass_2__pOS%(this%, p_abeClientInformation%, p_className%)
    Local l_abeClientInformation%, l_className%, l_parent%, l_loader%, l_c%, jt_0%, l_e%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_className = p_className
    Repeat
        l_parent = WebappClassLoaderInfo__s_getLoader_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AbeFactory__uget_useCustomLoader(this) <> 0) Then
            l_loader = AbeClassLoader__new_2(l_parent, jm_getKey_2__hOS(AbKeys__s_getInstance_0(), l_abeClientInformation, l_className))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_c = jm_loadClass_1__hS(l_loader, l_className)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_c
        Else
            l_c = jm_loadClass_1__hS(l_parent, l_className)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_c
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jr_concat(jr_str(jls_afee40bd8b2a4ef6), l_className), this, jr_str(jls_79353200fa19c5a9), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AbeFactory__uget_logUtil(this), jr_concat(jr_str(jls_afee40bd8b2a4ef6), l_className), this, jr_str(jls_79353200fa19c5a9), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_05101fc4955e5dc4 "getInstance(classname)"
; jstr jls_79353200fa19c5a9 "getClass(className)"
; jstr jls_a66db97fce20be10 "getInstance(className,params)"
; jstr jls_afee40bd8b2a4ef6 "Failure for: "

