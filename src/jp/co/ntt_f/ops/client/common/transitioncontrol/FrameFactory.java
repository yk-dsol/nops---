package jp.co.ntt_f.ops.client.common.transitioncontrol;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JFrame;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 起動に制限がある画面を生成するファクトリクラスです。</p>
 * <p>[詳 細] TransitionInitialDataに設定したデータをクラス初期化時に読み込み、
 *            そのデータをもとに、画面生成を制限します。<br>
 *            画面生成が制限される場合、"ダイアログを表示"、または、
 *            "既に開いている画面を前面に表示"のどちらかを実施します。<br>
 *            TransitionInitialDataに設定していない条件で画面生成が要求された
 *            場合、画面を生成します(制限条件無しと判断)。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048PT2 対応。</p>
 * <p>        2006/07/05 CWK2-0048PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 * @author 2006/07/05 西村 正英 CWK2-0048PT2 対応
 */
public final class FrameFactory {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FrameFactory.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 最大化された状態のビットマスク値です。
     */
    private static final int MAX_STATE = 7;

    /**
     * 遷移先画面クラスをkey、StatManageGroupをvalueに持つMap。
     */
    private static final Map STAT_MANAGE_GROUP_MAP = new HashMap();

    /**
     * 遷移先画面をkey、IStatManageをvalueに持つMap。
     */
    private static final Map STAT_MANAGE_MAP = new HashMap();

    /**
     * 排他制御に使用するロックです。
     */
    private static final Object LOCK = new Object();

    /**
     * 起動制限時に表示するダイアログのメッセージIDです。
     */
    private static final String DIALOG_MESSAGE_ID = "CZ00129";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FrameFactory.class);

    /**
     * <p>[概 要] 静的初期化ブロックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalInitialDataException 初期化データ誤りの場合
     */
    static {
        initialize(TransitionInitialData.getInitialData());
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FrameFactory() {
    }

    /**
     * <p>[概 要] 初期設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transitionData 初期化に使用する遷移データ
     * @throws IllegalInitialDataException 初期化データ誤りの場合
     */
    static void initialize(Class[][] transitionData) {
        if (MHH.isDebug()) {
            MHH.debug("initialize called");
        }
        synchronized (LOCK) {
            // Mapを初期化します。
            STAT_MANAGE_GROUP_MAP.clear();
            STAT_MANAGE_MAP.clear();

            if (transitionData == null) {
                throw new IllegalInitialDataException("data is null.");
            }
            // STAT_MANAGE_GROUP_MAPを構築します。
            for (int cnt = 0; cnt < transitionData.length; cnt++) {
                if (transitionData[cnt] == null) {
                    throw new IllegalInitialDataException(
                            "data[" + cnt + "] is null.");
                }
                if (transitionData[cnt].length != 3) {
                    throw new IllegalInitialDataException(
                            "length is Illegal(cnt = " + cnt + ").");
                }
                // 起動元画面クラス、起動先画面クラス、起動状態を管理するクラス
                // を取得します。
                Class fromCLClass     = transitionData[cnt][0];
                Class toCLClass       = transitionData[cnt][1];
                Class statManageClass = transitionData[cnt][2];

                if (fromCLClass == null) {
                    throw new IllegalInitialDataException(
                            "fromCLClass is null(cnt = " + cnt + ").");
                }
                if (toCLClass == null) {
                    throw new IllegalInitialDataException(
                            "toCLClass is null(cnt = " + cnt + ").");
                }
                if (statManageClass == null) {
                    throw new IllegalInitialDataException(
                            "statManageClass is null(cnt = " + cnt + ").");
                }

                // 起動先画面クラスに対応する起動状態管理グループを取得する。
                StatManageGroup statManageGroup =
                    (StatManageGroup)STAT_MANAGE_GROUP_MAP.get(toCLClass);
                if (statManageGroup == null) {
                    // 起動状態管理グループが存在しない場合は生成する。
                    statManageGroup = new StatManageGroup(toCLClass.getName());
                    STAT_MANAGE_GROUP_MAP.put(toCLClass, statManageGroup);
                }

                // 起動元画面クラスに対応する起動状態管理があるか確認する。
                IStatManage statManage = statManageGroup.get(fromCLClass);
                if (statManage != null) {
                    // 2重登録エラー
                    throw new IllegalInitialDataException("data overlaps.");
                }

                // 起動元画面に対応するIStatManageを登録する。
                statManageGroup.set(fromCLClass, statManageClass);
            }
            if (MHH.isDebug()) {
                StringBuffer sb = new StringBuffer();
                sb.append(STAT_MANAGE_GROUP_MAP.values());
                MHH.debug("STAT_MANAGE_GROUP_MAP");
                MHH.debug(sb.toString());
            }
        }
    }

    /**
     * <p>[概 要] 遷移先画面の生成を試みます。</p>
     * <p>[詳 細] クラス初期化時に指定された条件に基づき、遷移先画面の
     *            生成を試みます。<br>
     *            画面が既に起動されているため生成に失敗した場合
     *            (AlreadyCreatedException)、ダイアログを表示します。<br>
     *            上記以外の理由で画面の生成に失敗した場合(TransitionException)、
     *            エラーログ出力とダイアログ表示を実施します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 遷移元画面
     * @param toCLClass 遷移先画面クラス
     * @param data 生成判定に使用するデータ
     * @return 生成した遷移先画面
     * @throws AlreadyCreatedException 既に画面が起動されて場合
     * @throws TransitionException 既に起動されている以外の理由で画面を起動できない場合
     */
    public static AbstractFrame createOrDialog(AbstractFrame fromCL,
            Class toCLClass, ITransitionControlData data)
            throws AlreadyCreatedException, TransitionException {
        if (MHH.isDebug()) {
            MHH.debug("createOrDialog called");
        }
        AbstractFrame frame = null;
        try {
            try {
                frame = create(fromCL, toCLClass, data);
            } catch (AlreadyCreatedException e) {
                if (MHH.isDebug()) {
                    MHH.debug(e);
                }
                frame = e.getFrame();
                // 生成されている場合、ダイアログを表示する。
                String toCLFunctionName = getFunctionName(frame).replaceAll("1/2", "").replaceAll("2/2", "");
                String fromCLFunctionName = getFunctionName(fromCL);

                if (fromCL instanceof AbstractAsyncFrame) {

                    MonitoringDialog dialog = MonitoringDialog.createDialog((AbstractAsyncFrame)fromCL,
                                                                            fromCLFunctionName,
                                                                            null,
                                                                            DialogConstants.BUTTON_KIND_OK,
                                                                            DialogConstants.MESSAGE_KIND_WARNING,
                                                                            DIALOG_MESSAGE_ID,
                                                                            new String[]{toCLFunctionName});
                    // ダイアログを表示
                    dialog.showDialog();
                } else {

                    BaseDialog dialog = BaseDialog.createDialog(fromCL,
                                                                fromCLFunctionName,
                                                                null,
                                                                DialogConstants.BUTTON_KIND_OK,
                                                                DialogConstants.MESSAGE_KIND_WARNING,
                                                                DIALOG_MESSAGE_ID,
                                                                new String[]{toCLFunctionName});
                    // ダイアログを表示
                    dialog.showDialog();
                }
                throw e;
            }
        } catch (TransitionException e1) {
            writeErrorLog(fromCL, e1);
            throw e1;
        }
        return frame;
    }

    /**
     * <p>[概 要] 遷移先画面の生成を試みます。</p>
     * <p>[詳 細] クラス初期化時に指定された条件に基づき、遷移先画面の
     *            生成を試みます。<br>
     *            画面が既に起動されているため生成に失敗した場合、
     *            (AlreadyCreatedException)、既に起動済みの画面を前面に表示します。<br>
     *            上記以外の理由で画面の生成に失敗した場合(TransitionException)、
     *            エラーログ出力とダイアログ表示を実施します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 遷移元画面
     * @param toCLClass 遷移先画面クラス
     * @param data 生成判定に使用するデータ
     * @return 生成した遷移先画面
     * @throws AlreadyCreatedException 既に画面が起動されて場合
     * @throws TransitionException 既に起動されている以外の理由で画面を起動できない場合
     */
    public static AbstractFrame createOrShow(AbstractFrame fromCL,
            Class toCLClass, ITransitionControlData data)
            throws AlreadyCreatedException, TransitionException {
        if (MHH.isDebug()) {
            MHH.debug("createOrShow called");
        }
        AbstractFrame frame = null;
        try {
            frame = create(fromCL, toCLClass, data);
        } catch (AlreadyCreatedException e) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            frame = e.getFrame();
            // 画面の状態を判定
            if (frame.getExtendedState() == MAX_STATE) {
                // 画面の状態を最大化に設定
                frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            } else {
                // 画面の状態を通常に設定
                frame.setExtendedState(JFrame.NORMAL);
            }
            // 画面を最前面に移動
            frame.toFront();
            throw e;
        } catch (TransitionException e1) {
            writeErrorLog(fromCL, e1);
            throw e1;
        }
        return frame;
    }

    /**
     * <p>[概 要] 遷移先画面の生成を試みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 遷移元画面
     * @param toCLClass 遷移先画面クラス
     * @param data 生成判定に使用するデータ
     * @return 生成した遷移先画面
     * @throws AlreadyCreatedException 既に画面が起動されて場合
     * @throws TransitionException 既に起動されている以外の理由で画面を起動できない場合
     */
    private static AbstractFrame create(AbstractFrame fromCL,
            Class toCLClass, ITransitionControlData data)
            throws AlreadyCreatedException, TransitionException {
        if (MHH.isDebug()) {
            MHH.debug("create called");
            MHH.debug("fromCL : " + fromCL);
            MHH.debug("toCLClass : " + toCLClass);
            MHH.debug("data : " + data);
        }
        // 入力パラメータチェック
        if (fromCL == null) {
            if (MHH.isDebug()) {
                MHH.debug("fromCL is null");
            }
            throw new TransitionException("fromCL is null");
        }
        if (toCLClass == null) {
            if (MHH.isDebug()) {
                MHH.debug("toCLClass is null");
            }
            throw new TransitionException("toCLClass is null");
        }
        if (data == null) {
            if (MHH.isDebug()) {
                MHH.debug("data is null");
            }
            throw new TransitionException("data is null");
        }
        if (!AbstractFrame.class.isAssignableFrom(toCLClass)) {
            if (MHH.isDebug()) {
                MHH.debug("toCLClass is not AbstractFrame class");
            }
            throw new TransitionException("toCLClass is not AbstractFrame class");
        }

        AbstractFrame frame = null;
        synchronized (LOCK) {
            // 遷移先画面が既に生成されているか確認する。
            StatManageGroup statManageGroup =
                (StatManageGroup)STAT_MANAGE_GROUP_MAP.get(toCLClass);
            IStatManage statManage = null;
            if (statManageGroup != null) {
                if (MHH.isDebug()) {
                    MHH.debug("statManageGroup != null");
                }
                statManage = statManageGroup.get(fromCL.getClass());
                if (statManage != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("statManage != null");
                    }
                    frame = statManage.get(fromCL, data);

                    // 遷移先画面が生成されているか確認
                    if (frame != null) {
                        if (MHH.isDebug()) {
                            MHH.debug(toCLClass.getName() + " is already created.");
                        }
                        // 生成済みの場合、例外をスローする。
                        AlreadyCreatedException e = new AlreadyCreatedException(
                                toCLClass.getName() + " is already created.");
                        e.setFrame(frame);
                        throw e;
                    }
                }
            }

            // 遷移先画面を生成する。
            frame = (AbstractFrame)InstanceCreator.newInstance(
                    AbstractFrame.class, toCLClass.getName());
            if (statManage != null) {
                statManage.set(fromCL, frame, data);
                STAT_MANAGE_MAP.put(frame, statManage);
            }
            return frame;
        }
    }

    /**
     * <p>[概 要] 遷移先画面を閉じる時に起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toCL 生成した遷移先画面
     */
    public static void close(AbstractFrame toCL) {
        if (MHH.isDebug()) {
            MHH.debug("close called");
        }
        synchronized (LOCK) {
            IStatManage statManage = (IStatManage)STAT_MANAGE_MAP.get(toCL);
            if (statManage != null) {
                statManage.remove(toCL);
            }
        }
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 起動元画面
     * @param e エラーログの出力原因となった例外
     */
    private static void writeErrorLog(AbstractFrame frame, Exception e) {
        // 起動元画面の画面名の取得を試みる。
        String functionName = "";
        if (frame != null) {
            try {
                functionName = getFunctionName(frame).replaceAll("1/2", "").replaceAll("2/2", "");
            } catch (TransitionException e1) {
                // 取得に失敗した場合、その原因を設定する
                e = e1;
            }
        }
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
        logHelper.setException(e);
        logHelper.writeLog();

        if (frame instanceof AbstractAsyncFrame) {

            MonitoringDialog dialog = MonitoringDialog.createDialog((AbstractAsyncFrame)frame,
                                                                    functionName,
                                                                    null,
                                                                    DialogConstants.BUTTON_KIND_OK,
                                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                                    MESSAGE_ID_EXCEPTION);
            // ダイアログを表示
            dialog.showDialog();
        } else {

            BaseDialog dialog = BaseDialog.createDialog(frame,
                                                        functionName,
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_ERROR,
                                                        MESSAGE_ID_EXCEPTION);
            // ダイアログを表示
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] 画面名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 画面
     * @return 画面名
     * @throws TransitionException リフレクション起動エラー
     */
    private static String getFunctionName(AbstractFrame frame)
            throws TransitionException {
        if (MHH.isDebug()) {
            MHH.debug("getFunctionName called");
        }
        String functionName = null;
        Exception e = null;

        // 画面名を取得します。
        try {
            Field functionNameField =
                    frame.getClass().getDeclaredField("FUNCTION_NAME");
            functionNameField.setAccessible(true);
            Object obj = functionNameField.get(null);
            if (!String.class.isInstance(obj)) {
                e = new ClassCastException("object (FUNCTION_NAME" + ' ' + obj
                        + ") must be an instance of String");
            } else {
                functionName = (String)obj;
            }
        } catch (SecurityException x) {
            e = x;
        } catch (NoSuchFieldException x) {
            e = x;
        } catch (IllegalArgumentException x) {
            e = x;
        } catch (IllegalAccessException x) {
            e = x;
        }

        // 例外が発生している場合
        if (e != null) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw new TransitionException(e);
        }
        if (functionName == null) {
            if (MHH.isDebug()) {
                MHH.debug("functionName is null");
            }
            throw new TransitionException("functionName is null");
        }
        int index = functionName.indexOf(' ');
        if (index != -1) {
            functionName = functionName.substring(0, index);
        }
        return functionName;
    }
}

/*
 * $Log: FrameFactory.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */