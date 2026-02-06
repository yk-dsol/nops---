package jp.co.ntt_f.ops.client.base.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;


/**
 * <p>[概 要] EXCELのCSVファイルを出力するクラスです。</p>
 * <p>[詳 細] 引き渡された情報をCSV形式に変換して保存します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/02/07 v2_2-18 新規。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2007/02/07 金 鍾煥 初版
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class ExcelHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExcelHelper.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * 出力ファイルのエンコーディング
     */
    private static final String OUTPUT_ENCODING = "Windows-31J";

    /**
     * パラメータ数
     */
    private static final int FIXED_PARAMETER_SIZE = 3;

    /**
     * EXCEL連携処理プログラム名
     */
    private static final String EXCELBRIDGE = "ExcelBridge.exe";

    /**
     * 実行環境変数取得キー
     */
    private static final String RASPBERRYHOME = "raspberry.home";

    /**
     * ルートディレクトリパス
     */
    private static final String ROOTDIRPATH = System.getProperty(RASPBERRYHOME)
        + File.separator + AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME);

    /**
     * VisualBasicの連携プログラムのパス
     */
    private static final String VBEXEPATH = ROOTDIRPATH
        + File.separator + "lib" + File.separator + EXCELBRIDGE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ExcelHelper() {
    }

    /**
     * <p>[概 要] EXCEL出力連携プログラムを起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際の処理をするメソッドを呼出します。</p>
     * @param data ２次元構造のデータ
     * @param excelFileName EXCELマクロが定義されているEXCELファイル名
     * @param csvFileName 編集済みデータの出力先となるCSVファイル名
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws ExcelHelperException 処理中にエラーが発生した場合
     */
    public static void execReport(List data, String excelFileName, String csvFileName)
                                                    throws ExcelHelperException {

        execReport(data, excelFileName, csvFileName, new String[] {});
    }

    /**
     * <p>[概 要] EXCEL出力連携プログラムを起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param data ２次元構造のデータ
     * @param excelFileName EXCELマクロが定義されているEXCELファイル名
     * @param csvFileName 編集済みデータの出力先となるCSVファイル名
     * @param option EXCELマクロへ引き渡す任意のパラメータ
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws ExcelHelperException 処理中にエラーが発生した場合
     */
    public static void execReport(List data, String excelFileName, String csvFileName, String[] option)
                                                    throws ExcelHelperException {

        // 引数チェック
        if (data == null) {
            throw new IllegalArgumentException();
        }

        try {
            String csvFilePath = getCsvPath(csvFileName);

            saveCSVFile(data, csvFilePath);

            String[] command = null;

            int index = 0;
            command = new String[FIXED_PARAMETER_SIZE + option.length];
            command[index++] = "\"" + VBEXEPATH + "\"";
            command[index++] = "\"" + getExcelTemplatePath(excelFileName) + "\"";
            command[index++] = "\"" + csvFilePath + "\"";
            for (int i = 0; option != null && i < option.length; i++) {
                command[index++] = "\"" + option[i] + "\"";
            }

            Runtime.getRuntime().exec(command);

        } catch (IOException e) {
            // コマンド起動失敗
            throw new ExcelHelperException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param data ２次元構造のデータ
     * @param csvFilePath CSVファイルパス
     * @throws ExcelHelperException 処理中にエラーが発生した場合
     */
    private static void saveCSVFile(List data, String csvFilePath)
        throws ExcelHelperException {

        BufferedWriter bw = null;
        //III-V1-4 対応 追加開始
        FileOutputStream fileOutputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        //III-V1-4 対応 追加終了

        try {
            //指定されたFileオブジェクトにCSV出力
            File f = new File(csvFilePath);
            // エンコーディング指定
            //III-V1-4 対応 変更開始
            //bw = new BufferedWriter(new OutputStreamWriter
            //        (new FileOutputStream(f), OUTPUT_ENCODING));
            fileOutputStream = new FileOutputStream(f);
            outputStreamWriter = new OutputStreamWriter(fileOutputStream, OUTPUT_ENCODING);
            bw = new BufferedWriter(outputStreamWriter);
            //III-V1-4 対応 変更終了
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i != data.size(); i++) {
                List vctElm = (List) data.get(i);
                for (int j = 0; j != vctElm.size(); j++) {
                    if (j > 0) {
                        sb.append(",");
                    }
                    sb.append("\"");
                    Object item = vctElm.get(j);
                    if (item instanceof String) {
                        sb.append(((String)item).replaceAll("\"", "\"\""));
                    }
                    sb.append("\"");
                }
                bw.write(sb.toString());
                bw.newLine();
                sb.delete(0, sb.length());
            }
        } catch (IOException e) {
            // ファイル出力失敗
            throw new ExcelHelperException(e.getMessage(), e);
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
                //III-V1-4 対応 追加開始
                if(outputStreamWriter != null) {
                    outputStreamWriter.close();
                }
                if(fileOutputStream != null) {
                    fileOutputStream.close();
                }
                //III-V1-4 対応 追加終了
            } catch (IOException e) {
                // ファイルクローズ失敗
                throw new ExcelHelperException(e.getMessage(), e);
            }
        }
    }

    /**
     * <p>[概 要] EXCELのテンプレートファイルパスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param excelFileName EXCELマクロが定義されているEXCELファイル名
     * @return EXCELのテンプレートファイルパス
     */
    private static String getExcelTemplatePath(String excelFileName) {
        return ROOTDIRPATH
        + File.separator
        + "format"
        + File.separator
        + excelFileName;
    }

    /**
     * <p>[概 要] CSVファイルパスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvFileName 編集済みデータの出力先となるCSVファイル名
     * @return CSVファイルパス
     */
    private static String getCsvPath(String csvFileName) {
        return ROOTDIRPATH
        + File.separator
        + "temp"
        + File.separator
        + csvFileName;
    }
}


/*
 * $Log: ExcelHelper.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */