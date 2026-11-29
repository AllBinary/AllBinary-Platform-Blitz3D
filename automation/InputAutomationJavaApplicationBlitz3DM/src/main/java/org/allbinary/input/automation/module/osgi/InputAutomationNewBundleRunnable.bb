; jpackage org.allbinary.input.automation.module.osgi
; jclass InputAutomationNewBundleRunnable extends Object implements RunnableInterface
; jfield InputAutomationNewBundleRunnable logUtil commonStrings inputAutomationBundleActivator running fileBasicArrayList
Global InputAutomationNewBundleRunnable__sinit% = 0
Global InputAutomationNewBundleRunnable__sv_FILE% = 0
Function InputAutomationNewBundleRunnable__sget_FILE%()
    InputAutomationNewBundleRunnable__clinit()
    Return InputAutomationNewBundleRunnable__sv_FILE
    Return 0
End Function
Function InputAutomationNewBundleRunnable__sset_FILE%(v%)
    InputAutomationNewBundleRunnable__clinit()
    InputAutomationNewBundleRunnable__sv_FILE = v
    Return v
    Return 0
End Function
Global InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP% = 0
Function InputAutomationNewBundleRunnable__sget_JAR_DIR_PROP%()
    InputAutomationNewBundleRunnable__clinit()
    Return InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP
    Return 0
End Function
Function InputAutomationNewBundleRunnable__sset_JAR_DIR_PROP%(v%)
    InputAutomationNewBundleRunnable__clinit()
    InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP = v
    Return v
    Return 0
End Function
Global InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH% = 0
Function InputAutomationNewBundleRunnable__sget_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH%()
    InputAutomationNewBundleRunnable__clinit()
    Return InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH
    Return 0
End Function
Function InputAutomationNewBundleRunnable__sset_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH%(v%)
    InputAutomationNewBundleRunnable__clinit()
    InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH = v
    Return v
    Return 0
End Function
Global InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL% = 0
Function InputAutomationNewBundleRunnable__sget_MODULES_START_LEVEL%()
    InputAutomationNewBundleRunnable__clinit()
    Return InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL
    Return 0
End Function
Function InputAutomationNewBundleRunnable__sset_MODULES_START_LEVEL%(v%)
    InputAutomationNewBundleRunnable__clinit()
    InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL = v
    Return v
    Return 0
End Function
Function InputAutomationNewBundleRunnable__clinit%()
    If (InputAutomationNewBundleRunnable__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationNewBundleRunnable__sinit = 1
    Object__clinit()
    InputAutomationNewBundleRunnable__sv_FILE = jr_str(jls_1ec3bfecf409569c)
    InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP = jr_str(jls_df7990992b8e10ab)
    InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH = jr_str(jls_bad30f314fcd7cd9)
    InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL = 8
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__initFields%(this%)
    InputAutomationNewBundleRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationNewBundleRunnable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__init_1%(this%, p_inputAutomationBundleActivator%)
    Local l_inputAutomationBundleActivator%
    l_inputAutomationBundleActivator = p_inputAutomationBundleActivator
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationNewBundleRunnable__initFields(this)
    InputAutomationNewBundleRunnable__uset_inputAutomationBundleActivator(this, l_inputAutomationBundleActivator)
    InputAutomationNewBundleRunnable__uset_fileBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__new_1%(p_inputAutomationBundleActivator%)
    Local this%
    InputAutomationNewBundleRunnable__clinit()
    this = jnew(jcid_InputAutomationNewBundleRunnable, jsize_InputAutomationNewBundleRunnable)
    InputAutomationNewBundleRunnable__init_1(this, p_inputAutomationBundleActivator)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_isRunning_0%(this%)
    Return InputAutomationNewBundleRunnable__uget_running(this)
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    InputAutomationNewBundleRunnable__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_updateModules_0%(this%)
    Local l_list%, l_size%, l_bundle%, l_index%, jfirst_N73647%
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jr_str(jls_c2b17852c3466535))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_findNewModules_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bundle = 0
    l_index = 0
    jfirst_N73647 = 1
    Repeat
        If (Not jfirst_N73647) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73647 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bundle = jm_install_1__hO(this, jm_get_1__hI(l_list, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_bundle <> 0) Then
            jm_start_1__hI(l_bundle, InputAutomationNewBundleRunnable__sget_MODULES_START_LEVEL())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_getAllJarSymbolicNameHashMap_0%(this%)
    Local l_hashMap%, l_jarFileBasicArrayList%, l_size%, l_file%, l_index%, jfirst_N74175%, l_fileInputStream%
    Local l_jarInputStream%, l_manifest%, l_symbolicName%
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jr_str(jls_f8d87d5fc9af436b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jarFileBasicArrayList = jm_getJarModuleFileBasicArrayList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jr_str(jls_6512d6f27a516d92), jr_strOf(l_jarFileBasicArrayList)), this, jr_str(jls_f8d87d5fc9af436b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_jarFileBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = 0
    l_index = 0
    jfirst_N74175 = 1
    Repeat
        If (Not jfirst_N74175) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74175 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_file = jm_get_1__hI(l_jarFileBasicArrayList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_file) = 0) Then
            l_fileInputStream = FileInputStream__new_1(l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_jarInputStream = JarInputStream__new_1(l_fileInputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_manifest = jm_getManifest_0(l_jarInputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_manifest = 0) Then
            Else
                l_symbolicName = jm_getValue_1__hS(jm_getMainAttributes_0(l_manifest), Constants__sget_BUNDLE_SYMBOLICNAME())
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_symbolicName <> 0) Then
                    jm_put_2__hSO(l_hashMap, l_symbolicName, URL__new_1(jr_concat(InputAutomationNewBundleRunnable__sget_FILE(), jm_getAbsolutePath_0(l_file))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_getJarModuleFileBasicArrayList_0%(this%)
    Local l_baseJarPath%, l_jarFileFilter%, l_path%, l_file%
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jr_str(jls_27fb5b1ccee4547e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_baseJarPath = System__s_getProperty_1__hS(InputAutomationNewBundleRunnable__uget_JAR_DIR_PROP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_startsWith_1__hS(l_baseJarPath, InputAutomationNewBundleRunnable__sget_FILE()) <> 0) Then
        l_baseJarPath = jm_substring_1__hI(l_baseJarPath, jm_length_0(InputAutomationNewBundleRunnable__sget_FILE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_jarFileFilter = BasicFileFilterUtil__s_getInstance_1__hS(jr_str(jls_75275a5692cddbf3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_path = jr_concat(l_baseJarPath, InputAutomationNewBundleRunnable__sget_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH())
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jr_str(jls_f0444842e77761f6), l_path), this, jr_str(jls_27fb5b1ccee4547e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = File__new_1(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_0fe046c9854bf1cf), jm_getAbsolutePath_0(l_file)), jr_str(jls_e5ee35901430ca08)), jr_strOfBool(jm_isDirectory_0(l_file))), this, jr_str(jls_27fb5b1ccee4547e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_search_2__hOU(SubDirectory__s_getInstance_0(), l_jarFileFilter, FileWrapperUtil__s_wrapFile_1__hO(l_file))
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_getInstalledJarSymbolicNameBasicArrayList_0%(this%)
    Local l_vector%, l_bundleContext%, l_bundleArray%, l_index%, jfirst_N75623%, l_bundle%
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jr_str(jls_cb9e22974ff95637))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bundleContext = InputAutomationBundleActivator__s_getBundleContext_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bundleArray = jm_getBundles_0(l_bundleContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_bundleArray <> 0) Then
        jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jr_str(jls_44b8c2dff321503f), jr_strOfLong(jr_alen(l_bundleArray))), this, jr_str(jls_18511b618eb483d8))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N75623 = 1
        Repeat
            If (Not jfirst_N75623) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75623 = 0
            If (Not (l_index < jr_alen(l_bundleArray))) Then
                Exit
            EndIf
            l_bundle = jr_aget(l_bundleArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getSymbolicName_0(l_bundle))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_isInstalled_1__pS%(this%, p_symbolicName%)
    Local l_symbolicName%, l_list%, l_size%, l_nextSymbolicName%, l_index%, jfirst_N76035%
    l_symbolicName = p_symbolicName
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), l_symbolicName), this, jr_str(jls_084ac7f81617b55c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getInstalledJarSymbolicNameBasicArrayList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextSymbolicName = 0
    l_index = 0
    jfirst_N76035 = 1
    Repeat
        If (Not jfirst_N76035) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76035 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextSymbolicName = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_nextSymbolicName, l_symbolicName) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_findNewModules_0%(this%)
    Local l_vector%, l_hashMap%, l_set%, l_symbolicNameArray%, l_size%, l_index%, jfirst_N76608%
    Local l_symbolicName%
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jr_str(jls_13558eead2f17d39))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_getAllJarSymbolicNameHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jr_str(jls_d9514da77f2f16ca), jr_strOf(l_hashMap)), this, jr_str(jls_13558eead2f17d39))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_symbolicNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_symbolicNameArray)
    l_index = 0
    jfirst_N76608 = 1
    Repeat
        If (Not jfirst_N76608) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76608 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_symbolicName = jr_aget(l_symbolicNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInstalled_1__hS(this, l_symbolicName) = 0) Then
            jm_add_1__hU(l_vector, jm_get_1__hS(l_hashMap, l_symbolicName))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_install_1__pO%(this%, p_url%)
    Local l_url%, l_bundleContext%
    l_url = p_url
    jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), jr_strOf(l_url)), this, jr_str(jls_19ad89bc3e3c9d7e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bundleContext = InputAutomationBundleActivator__s_getBundleContext_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_installBundle_1__hS(l_bundleContext, jm_toString_0(l_url))
    Return 0
    Return 0
End Function
Function InputAutomationNewBundleRunnable__m_run_0%(this%)
    Local l_timeHelper%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_START(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jgetf_RUN(InputAutomationNewBundleRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_timeHelper = TimeDelayHelper__new_1(1000)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_isRunning_0(this) <> 0)
            jm_setStartTimeTNT_0(l_timeHelper)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(InputAutomationNewBundleRunnable__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateModules_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_END(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jgetf_RUN(InputAutomationNewBundleRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InputAutomationNewBundleRunnable__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationNewBundleRunnable__uget_commonStrings(this)), this, jgetf_RUN(InputAutomationNewBundleRunnable__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_084ac7f81617b55c "isInstalled"
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_13558eead2f17d39 "findNewModules"
; jstr jls_18511b618eb483d8 "getInputAutomationModuleServices"
; jstr jls_19ad89bc3e3c9d7e "install"
; jstr jls_1ec3bfecf409569c "file:"
; jstr jls_27fb5b1ccee4547e "getJarModuleFileBasicArrayList"
; jstr jls_44b8c2dff321503f "bundleArray: "
; jstr jls_6512d6f27a516d92 "Jar Module Files: "
; jstr jls_75275a5692cddbf3 ".jar"
; jstr jls_bad30f314fcd7cd9 "ia/auto"
; jstr jls_c2b17852c3466535 "updateModules"
; jstr jls_cb9e22974ff95637 "getInstalledJarSymbolicNameBasicArrayList"
; jstr jls_d9514da77f2f16ca "All: "
; jstr jls_df7990992b8e10ab "org.knopflerfish.gosg.jars"
; jstr jls_e5ee35901430ca08 " isDirectory: "
; jstr jls_f0444842e77761f6 "Path: "
; jstr jls_f8d87d5fc9af436b "getAllJarSymbolicNameHashMap"

