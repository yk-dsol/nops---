package jp.co.ntt_f.ops.client.monitoring.common;

import java.io.FileInputStream;
//CWK2-0089 SI3 追加行
import java.io.IOException;
import java.util.HashSet;
import java.util.Properties;

//CWK2-0089 SI3 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;

/**
 * <p>[概 要] 指定されたユーザに関する属性情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/17 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 * @author 2006/2/17 梶村 健太 CWK2-0089 SI3 対応
 */
public final class OpcDefaultSort {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcDefaultSort.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 属性情報格納ディレクトリ名です。
     */
    private static final String OPCDS_PROPS_DIR = "apconfig";

    /**
     * 属性情報プロパティーファイル名です。
     */
    private static final String OPCDS_PROPS_NAME = "OpcDefaultSort.properties";

    /**
     * 属性情報よりソートキーを取得する為のキーです。
     */
    public static final String[] ATTR_OPC_KEY = {"key1", "key2", "key3", "key4"};

    /**
     * 属性情報より並べ替え順を取得する為のキーです。
     */
    public static final String[] ATTR_OPC_ORDER = {"order1", "order2", "order3", "order4"};

    /**
     * 業務区分CD（監視端末管理業務）です。
     */
    public static final int GYOUMU_ID_TERMMANAGE = 0;

    /**
     * 業務区分CD（警報確認詳細画面）です。
     */
    public static final int GYOUMU_ID_MONITORING = 1;

    /**
     * 業務区分CD（故障発生状況一覧画面）です。
     */
    public static final int GYOUMU_ID_TRBLGEN = 2;

    /**
     * 業務区分CD（停電発生状況一覧画面）です。
     */
    public static final int GYOUMU_ID_POWERGEN = 3;

    /**
     * 業務区分CD（通信異常発生状況一覧画面）です。
     */
    public static final int GYOUMU_ID_COMMGEN = 4;

    /**
     * 業務区分CD（Ｂ系警報発生状況一覧画面）です。
     */
    public static final int GYOUMU_ID_BKUPGEN = 5;

    /**
     * 業務区分CD（ビル状況詳細画面）です。
     */
    public static final int GYOUMU_ID_BILSTTN = 6;

    /**
     * 業務区分名称です。
     */
    public static final String[] GYOUMU_KBN = {"TermManage",
            "ConfirmAlarmDetail",
            "TrblGenSttnList",
            "PowerfailGenSttnList",
            "CommTrblGenSttnList",
            "BkupAlarmGenSttnList",
            "BilSttnDetail"};

    /**
     * ソートキーの要素数です。
     */
    public static final int[] ITEM_MAX = {4, 7, 11, 11, 11, 10, 5};

    /**
     * ソートキーの最小要素数です。
     */
    public static final int ITEM_MIN = 1;

    /**
     * 並び順（昇順）です。
     */
    public static final int ORDER_ASD = 1;

    /**
     * 並び順（降順）です。
     */
    public static final int ORDER_DSD = 2;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static OpcDefaultSort thisInstance = new OpcDefaultSort();

    /**
     * 属性情報のプロパティーファイルです。
     */
    private Properties props;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OpcDefaultSort() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static OpcDefaultSort getInstance() {
        thisInstance.loadProps();
        return thisInstance;
    }

    /**
     * <p>[概 要] 指定されたユーザに関する属性情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param gyoumuKbn      業務区分
     * @return OPCソート可・不可
     */
    public boolean getAttribute(int gyoumuKbn) {

        String[] key = {"", "", "", ""};
        String[] order = {"", "", "", ""};

        StringBuffer sb = new StringBuffer();

        // 引数のチェックを行う
        if (gyoumuKbn > GYOUMU_KBN.length) {
            return false;
        }
        // 業務区分名称を取得
        sb.append(GYOUMU_KBN[gyoumuKbn]);

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        sb.append(clientInfo.getUserKbnCd());

        String keyName = new String(sb);

        // ソートキー重複チェック用
        HashSet opcKeySet = new HashSet();

        // 属性情報のプロパティーファイルがある場合
        if (props != null) {
            // ソートキー、並べ替え順を全て取得します。
            for (int i = 0; i < ATTR_OPC_KEY.length; i++) {
                key[i] = props.getProperty(keyName + "." + ATTR_OPC_KEY[i]);
                // ソートキー情報が取得できなかった場合
                if (key[i] == null) {
                    return false;
                }
                order[i] = props.getProperty(keyName + "." + ATTR_OPC_ORDER[i]);
                // 並べ替え順情報が取得できなかった場合
                if (order[i] == null) {
                    return false;
                }

                // ソートキー重複チェック用のHashSetに追加し、
                // セットが指定された要素を保持していた場合（空文字は除く）
                if (!opcKeySet.add(key[i]) && !key[i].equals("")) {
                    return false;
                }
            }
            // ソートキー１が無い場合
            if (key[0].equals("")) {
                return false;
            }
            // 並べ替え順１が無い場合
            if (order[0].equals("")) {
                return false;
            }
            // ソートキー２が存在しているが並べ替え順２が無い場合
            if (!key[1].equals("") && order[1].equals("")) {
                return false;
            }
            // ソートキー３が存在しているが並べ替え順３が無い場合
            if (!key[2].equals("") && order[2].equals("")) {
                return false;
            }
            // ソートキー４が存在しているが並べ替え順４が無い場合
            if (!key[3].equals("") && order[3].equals("")) {
                return false;
            }
            // ソート情報の範囲をチェック
            if (!isKeyLimit(key, gyoumuKbn)) {
                return false;
            }
            // 並び順情報の範囲をチェック
            if (!isOrderLimit(order, gyoumuKbn)) {
                return false;
            }
            // 中抜け設定をチェック
            if (key[1].equals("")) {
                if (!key[2].equals("") || !key[3].equals("")) {
                    return false;
                }
            }
            if (key[2].equals("")) {
                if (!key[3].equals("")) {
                    return false;
                }
            }
            // ソート情報、並び順情報を格納
            boolean[] border = convertOrder(order);
            OpcSortParameters parameters = OpcSortParameters.getInstance();
            parameters.setKey(key);
            parameters.setOrder(border);
            return true;
        }
        // ファイル取得エラーのためOPCソート不可を通知
        return false;
    }

    /**
     * <p>[概 要] 指定されたソート情報の範囲チェック結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkey ソート情報
     * @param patern 業務区分
     * @return OPCソート可・不可
     */
    private boolean isKeyLimit(String[] newkey, int patern) {
        try {
            for (int i = 0; i < ATTR_OPC_KEY.length; i++) {
                if (!newkey[i].equals("")) {
                    if (Integer.parseInt(newkey[i]) < ITEM_MIN) {
                        return false;
                    }
                    if (ITEM_MAX[patern] < Integer.parseInt(newkey[i])) {
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 指定された並び順情報の範囲チェック結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neworder 並び順情報
     * @param patern 業務区分
     * @return OPCソート可・不可
     */
    private boolean isOrderLimit(String[] neworder, int patern) {
        try {
            for (int i = 0; i < ATTR_OPC_ORDER.length; i++) {
                if (!neworder[i].equals("")) {
                    if (Integer.parseInt(neworder[i]) != ORDER_ASD) {
                        if (Integer.parseInt(neworder[i]) != ORDER_DSD) {
                            return false;
                        }
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 指定された並び順情報の範囲チェック結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neworder 並び順情報
     * @return 並び順変換結果
     */
    private boolean[] convertOrder(String[] neworder) {
        boolean[] order = {false, false, false, false};
        for (int i = 0; i < ATTR_OPC_ORDER.length; i++) {
            if (neworder[i].equals("1")) {
                order[i] = true;
            }
        }
        return order;
    }

    /**
     * <p>[概 要] 属性情報のプロパティーファイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void loadProps() {
        if (props == null) {
            // プロパティオブジェクトを生成
            props = new Properties();
            // クライアント設定ディレクトリのパスを取得
            String configPath = ClientCommonPathConstants.OPS_ROOT_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + OPCDS_PROPS_DIR
                                + ClientUtil.FILE_SEPARATOR;

            // CWK2-0089 SI3 修正開始
            //try {
            //    // 入力ストリームを生成
            //    FileInputStream inputStream = new FileInputStream(configPath + OPCDS_PROPS_NAME);
            //    // プロパティファイルの読込み
            //    props.load(inputStream);
            //    // 入力ストリームを閉じる
            //    inputStream.close();
            //} catch (Exception e) {
            //    props = null;
            //}
            FileInputStream inputStream = null;
            try {
                // 入力ストリームを生成
                inputStream = new FileInputStream(configPath + OPCDS_PROPS_NAME);
                // プロパティファイルの読込み
                props.load(inputStream);
            } catch (Exception e) {
                props = null;
            } finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException fosCloseEx) {
                        // 警告ログを出力
                        WarningLogHelper warningLogHelper = new WarningLogHelper();
                        warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getPersonalUserId());
                        warningLogHelper.setMessageId("LZ00110");
                        warningLogHelper.setException(fosCloseEx);
                        warningLogHelper.writeLog();
                    }
                }
            }
            // CWK2-0089 SI3 修正終了
        }
    }
}

/*
 * $Log: OpcDefaultSort.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
